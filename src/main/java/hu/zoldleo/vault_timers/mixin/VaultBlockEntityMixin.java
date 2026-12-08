package hu.zoldleo.vault_timers.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.serialization.Codec;
import hu.zoldleo.vault_timers.TimerVaultServerData;
import net.minecraft.world.level.block.entity.vault.VaultBlockEntity;
import net.minecraft.world.level.block.entity.vault.VaultServerData;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(VaultBlockEntity.class)
public class VaultBlockEntityMixin {
    @WrapOperation(method = "<init>", at = @At(value = "NEW", target = "net/minecraft/world/level/block/entity/vault/VaultServerData"))
    public VaultServerData swapData(Operation<VaultServerData> original) {
        return new TimerVaultServerData();
    }

    @ModifyArg(method = "saveAdditional", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/storage/ValueOutput;store(Ljava/lang/String;Lcom/mojang/serialization/Codec;Ljava/lang/Object;)V", ordinal = 2))
    public Codec<TimerVaultServerData> saveData(Codec<TimerVaultServerData> codec) {
        return TimerVaultServerData.CODEC;
    }

    @ModifyArg(method = "loadAdditional", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/storage/ValueInput;read(Ljava/lang/String;Lcom/mojang/serialization/Codec;)Ljava/util/Optional;", ordinal = 0))
    public Codec<TimerVaultServerData> loadData(Codec<TimerVaultServerData> codec) {
        return TimerVaultServerData.CODEC;
    }
}
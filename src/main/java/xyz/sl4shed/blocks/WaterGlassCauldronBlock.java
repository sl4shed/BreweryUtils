package xyz.sl4shed.blocks;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.cauldron.CauldronInteraction;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.LayeredCauldronBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import org.jspecify.annotations.NonNull;

public class WaterGlassCauldronBlock extends LayeredCauldronBlock {

    public WaterGlassCauldronBlock(BlockBehaviour.Properties properties) {
        super(
                Biome.Precipitation.RAIN,
                CauldronInteraction.WATER,
                properties
        );
    }

    @Override
    public @NonNull MapCodec<LayeredCauldronBlock> codec() {
        return CODEC;
    }
}
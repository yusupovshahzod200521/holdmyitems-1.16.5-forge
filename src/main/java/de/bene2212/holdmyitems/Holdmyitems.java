package de.bene2212.holdmyitems;

import de.bene2212.holdmyitems.config.HoldMyItemsClientConfig;
import de.bene2212.holdmyitems.util.HoldMyItemsTags;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;

@Mod("holdmyitems")
public class Holdmyitems {
    public static final String MOD_ID = "holdmyitems";

    public Holdmyitems() {
        HoldMyItemsTags.init();
        ModLoadingContext.get().registerConfig(ModConfig.Type.CLIENT, HoldMyItemsClientConfig.SPEC, "holdmyitems-client.toml");
    }
}

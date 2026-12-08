package me.chubbyduck.canvas.paper;

import me.chubbyduck.canvas.elements.Nodes;
import me.chubbyduck.canvas.elements.Themes;
import org.bukkit.plugin.java.JavaPlugin;
import org.jspecify.annotations.NullMarked;

/**
 * The standalone Canvas plugin; dependents register nodes with {@code CanvasRuntime.get().register(...)}.
 */
@NullMarked
public class CanvasPlugin extends JavaPlugin {

    @Override
    public void onEnable() {
        this.saveDefaultConfig();
        CanvasRuntime.bootstrap(this)
            .registerTheme(Themes.ORE, Themes.ORE_DARK)
            .register(Nodes.defaults())
            .requirePack(this.getConfig().getBoolean("require-pack", false))
            .start();
    }

}

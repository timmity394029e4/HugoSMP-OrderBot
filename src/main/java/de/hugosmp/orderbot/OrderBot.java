package de.hugosmp.orderbot;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.minecraft.text.Text;

import static net.fabricmc.fabric.api.client.command.v2.ClientCommandManager.*;

public class OrderBot implements ClientModInitializer {

    private static boolean enabled = false;

    @Override
    public void onInitializeClient() {

        ClientCommandRegistrationCallback.EVENT.register((dispatcher, registryAccess) -> {

            dispatcher.register(literal("orderbot")
                .then(literal("start").executes(context -> {
                    enabled = true;
                    context.getSource().sendFeedback(
                        Text.literal("HugoSMP OrderBot aktiviert!")
                    );
                    return 1;
                }))
                .then(literal("stop").executes(context -> {
                    enabled = false;
                    context.getSource().sendFeedback(
                        Text.literal("HugoSMP OrderBot deaktiviert!")
                    );
                    return 1;
                }))
            );
        });
    }
}

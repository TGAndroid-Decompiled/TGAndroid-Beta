package defpackage;

import org.telegram.tgnet.TLRPC;
public final class mb7 implements Runnable {
    public final byte a;
    public final ef7 b;
    public final TLRPC.Chat c;

    public mb7(ef7 ef7Var, TLRPC.Chat chat, byte b) {
        this.a = b;
        this.b = ef7Var;
        this.c = chat;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.c;
        ef7 ef7Var = this.b;
        switch (b) {
            case 0:
                ef7Var.getNotificationCenter().k(91, chat);
                return;
            case 1:
                ef7Var.E(chat.id, true);
                return;
            case 2:
                ef7Var.getNotificationCenter().k(91, chat);
                return;
            case 3:
                ef7Var.getNotificationCenter().k(324, Long.valueOf(chat.id), Boolean.valueOf(chat.forum), Boolean.valueOf(chat.forum_tabs), Boolean.valueOf(chat.forum_sidebar));
                return;
            case 4:
                ef7Var.h5(null);
                ef7Var.getNotificationCenter().k(352, Long.valueOf(chat.id), Boolean.valueOf(chat.collapsed_in_dialogs));
                ef7Var.getNotificationCenter().k(3, new Object[0]);
                return;
            default:
                ef7Var.g(chat);
                return;
        }
    }
}

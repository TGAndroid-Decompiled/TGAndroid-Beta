package defpackage;

import org.telegram.tgnet.TLRPC;
public final class gh7 implements Runnable {
    public final byte a;
    public final pk7 b;
    public final TLRPC.Chat c;

    public gh7(pk7 pk7Var, TLRPC.Chat chat, byte b) {
        this.a = b;
        this.b = pk7Var;
        this.c = chat;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.c;
        pk7 pk7Var = this.b;
        switch (b) {
            case 0:
                pk7Var.getNotificationCenter().k(93, chat);
                return;
            case 1:
                pk7Var.E(chat.id, true);
                return;
            case 2:
                pk7Var.getNotificationCenter().k(93, chat);
                return;
            case 3:
                pk7Var.getNotificationCenter().k(329, Long.valueOf(chat.id), Boolean.valueOf(chat.forum), Boolean.valueOf(chat.forum_tabs), Boolean.valueOf(chat.forum_sidebar));
                return;
            case 4:
                pk7Var.k5(null);
                pk7Var.getNotificationCenter().k(357, Long.valueOf(chat.id), Boolean.valueOf(chat.collapsed_in_dialogs));
                pk7Var.getNotificationCenter().k(3, new Object[0]);
                return;
            default:
                pk7Var.g(chat);
                return;
        }
    }
}

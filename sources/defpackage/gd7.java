package defpackage;

import org.telegram.tgnet.TLRPC;
public final class gd7 implements Runnable {
    public final byte a;
    public final zg7 b;
    public final TLRPC.Chat c;

    public gd7(zg7 zg7Var, TLRPC.Chat chat, byte b) {
        this.a = b;
        this.b = zg7Var;
        this.c = chat;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.c;
        zg7 zg7Var = this.b;
        switch (b) {
            case 0:
                zg7Var.getNotificationCenter().k(91, chat);
                return;
            case 1:
                zg7Var.E(chat.id, true);
                return;
            case 2:
                zg7Var.getNotificationCenter().k(91, chat);
                return;
            case 3:
                zg7Var.getNotificationCenter().k(324, Long.valueOf(chat.id), Boolean.valueOf(chat.forum), Boolean.valueOf(chat.forum_tabs), Boolean.valueOf(chat.forum_sidebar));
                return;
            case 4:
                zg7Var.g5(null);
                zg7Var.getNotificationCenter().k(352, Long.valueOf(chat.id), Boolean.valueOf(chat.collapsed_in_dialogs));
                zg7Var.getNotificationCenter().k(3, new Object[0]);
                return;
            default:
                zg7Var.g(chat);
                return;
        }
    }
}

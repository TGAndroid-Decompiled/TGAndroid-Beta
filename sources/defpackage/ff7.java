package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ff7 implements Runnable {
    public final byte a;
    public final lj7 b;
    public final TLRPC.Chat c;

    public ff7(lj7 lj7Var, TLRPC.Chat chat, byte b) {
        this.a = b;
        this.b = lj7Var;
        this.c = chat;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.c;
        lj7 lj7Var = this.b;
        switch (b) {
            case 0:
                lj7Var.getNotificationCenter().k(93, chat);
                return;
            case 1:
                lj7Var.E(chat.id, true);
                return;
            case 2:
                lj7Var.getNotificationCenter().k(93, chat);
                return;
            case 3:
                lj7Var.getNotificationCenter().k(326, Long.valueOf(chat.id), Boolean.valueOf(chat.forum), Boolean.valueOf(chat.forum_tabs), Boolean.valueOf(chat.forum_sidebar));
                return;
            case 4:
                lj7Var.i5(null);
                lj7Var.getNotificationCenter().k(354, Long.valueOf(chat.id), Boolean.valueOf(chat.collapsed_in_dialogs));
                lj7Var.getNotificationCenter().k(3, new Object[0]);
                return;
            default:
                lj7Var.g(chat);
                return;
        }
    }
}

package defpackage;

import org.telegram.tgnet.TLRPC;
public final class cf7 implements Runnable {
    public final byte a;
    public final ij7 b;
    public final TLRPC.Chat c;

    public cf7(ij7 ij7Var, TLRPC.Chat chat, byte b) {
        this.a = b;
        this.b = ij7Var;
        this.c = chat;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.c;
        ij7 ij7Var = this.b;
        switch (b) {
            case 0:
                ij7Var.getNotificationCenter().k(93, chat);
                return;
            case 1:
                ij7Var.E(chat.id, true);
                return;
            case 2:
                ij7Var.getNotificationCenter().k(93, chat);
                return;
            case 3:
                ij7Var.getNotificationCenter().k(326, Long.valueOf(chat.id), Boolean.valueOf(chat.forum), Boolean.valueOf(chat.forum_tabs), Boolean.valueOf(chat.forum_sidebar));
                return;
            case 4:
                ij7Var.i5(null);
                ij7Var.getNotificationCenter().k(354, Long.valueOf(chat.id), Boolean.valueOf(chat.collapsed_in_dialogs));
                ij7Var.getNotificationCenter().k(3, new Object[0]);
                return;
            default:
                ij7Var.g(chat);
                return;
        }
    }
}

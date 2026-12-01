package defpackage;

import org.telegram.tgnet.TLRPC;
public final class nc7 implements Runnable {
    public final byte a;
    public final fg7 b;
    public final TLRPC.Chat c;

    public nc7(fg7 fg7Var, TLRPC.Chat chat, byte b) {
        this.a = b;
        this.b = fg7Var;
        this.c = chat;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.c;
        fg7 fg7Var = this.b;
        switch (b) {
            case 0:
                fg7Var.getNotificationCenter().k(91, chat);
                return;
            case 1:
                fg7Var.E(chat.id, true);
                return;
            case 2:
                fg7Var.getNotificationCenter().k(91, chat);
                return;
            case 3:
                fg7Var.getNotificationCenter().k(324, Long.valueOf(chat.id), Boolean.valueOf(chat.forum), Boolean.valueOf(chat.forum_tabs), Boolean.valueOf(chat.forum_sidebar));
                return;
            case 4:
                fg7Var.h5(null);
                fg7Var.getNotificationCenter().k(352, Long.valueOf(chat.id), Boolean.valueOf(chat.collapsed_in_dialogs));
                fg7Var.getNotificationCenter().k(3, new Object[0]);
                return;
            default:
                fg7Var.g(chat);
                return;
        }
    }
}

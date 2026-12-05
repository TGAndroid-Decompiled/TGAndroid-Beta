package defpackage;

import org.telegram.tgnet.TLRPC;
public final class cd7 implements Runnable {
    public final byte a;
    public final kh7 b;
    public final TLRPC.Chat c;

    public cd7(kh7 kh7Var, TLRPC.Chat chat, byte b) {
        this.a = b;
        this.b = kh7Var;
        this.c = chat;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.c;
        kh7 kh7Var = this.b;
        switch (b) {
            case 0:
                kh7Var.getNotificationCenter().k(93, chat);
                return;
            case 1:
                kh7Var.E(chat.id, true);
                return;
            case 2:
                kh7Var.getNotificationCenter().k(93, chat);
                return;
            case 3:
                kh7Var.getNotificationCenter().k(326, Long.valueOf(chat.id), Boolean.valueOf(chat.forum), Boolean.valueOf(chat.forum_tabs), Boolean.valueOf(chat.forum_sidebar));
                return;
            case 4:
                kh7Var.i5(null);
                kh7Var.getNotificationCenter().k(354, Long.valueOf(chat.id), Boolean.valueOf(chat.collapsed_in_dialogs));
                kh7Var.getNotificationCenter().k(3, new Object[0]);
                return;
            default:
                kh7Var.g(chat);
                return;
        }
    }
}

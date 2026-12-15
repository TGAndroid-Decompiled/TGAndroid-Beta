package defpackage;

import org.telegram.tgnet.TLRPC;
public final class gf7 implements Runnable {
    public final byte a;
    public final mj7 b;
    public final TLRPC.Chat c;

    public gf7(mj7 mj7Var, TLRPC.Chat chat, byte b) {
        this.a = b;
        this.b = mj7Var;
        this.c = chat;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.c;
        mj7 mj7Var = this.b;
        switch (b) {
            case 0:
                mj7Var.getNotificationCenter().k(93, chat);
                return;
            case 1:
                mj7Var.E(chat.id, true);
                return;
            case 2:
                mj7Var.getNotificationCenter().k(93, chat);
                return;
            case 3:
                mj7Var.getNotificationCenter().k(326, Long.valueOf(chat.id), Boolean.valueOf(chat.forum), Boolean.valueOf(chat.forum_tabs), Boolean.valueOf(chat.forum_sidebar));
                return;
            case 4:
                mj7Var.i5(null);
                mj7Var.getNotificationCenter().k(354, Long.valueOf(chat.id), Boolean.valueOf(chat.collapsed_in_dialogs));
                mj7Var.getNotificationCenter().k(3, new Object[0]);
                return;
            default:
                mj7Var.g(chat);
                return;
        }
    }
}

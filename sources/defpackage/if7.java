package defpackage;

import org.telegram.tgnet.TLRPC;
public final class if7 implements Runnable {
    public final byte a;
    public final oj7 b;
    public final TLRPC.Chat c;

    public if7(oj7 oj7Var, TLRPC.Chat chat, byte b) {
        this.a = b;
        this.b = oj7Var;
        this.c = chat;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.c;
        oj7 oj7Var = this.b;
        switch (b) {
            case 0:
                oj7Var.getNotificationCenter().k(93, chat);
                return;
            case 1:
                oj7Var.E(chat.id, true);
                return;
            case 2:
                oj7Var.getNotificationCenter().k(93, chat);
                return;
            case 3:
                oj7Var.getNotificationCenter().k(326, Long.valueOf(chat.id), Boolean.valueOf(chat.forum), Boolean.valueOf(chat.forum_tabs), Boolean.valueOf(chat.forum_sidebar));
                return;
            case 4:
                oj7Var.i5(null);
                oj7Var.getNotificationCenter().k(354, Long.valueOf(chat.id), Boolean.valueOf(chat.collapsed_in_dialogs));
                oj7Var.getNotificationCenter().k(3, new Object[0]);
                return;
            default:
                oj7Var.g(chat);
                return;
        }
    }
}

package defpackage;

import org.telegram.tgnet.TLRPC;
public final class fd7 implements Runnable {
    public final byte a;
    public final yg7 b;
    public final TLRPC.Chat c;

    public fd7(yg7 yg7Var, TLRPC.Chat chat, byte b) {
        this.a = b;
        this.b = yg7Var;
        this.c = chat;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.c;
        yg7 yg7Var = this.b;
        switch (b) {
            case 0:
                yg7Var.getNotificationCenter().k(91, chat);
                return;
            case 1:
                yg7Var.E(chat.id, true);
                return;
            case 2:
                yg7Var.getNotificationCenter().k(91, chat);
                return;
            case 3:
                yg7Var.getNotificationCenter().k(324, Long.valueOf(chat.id), Boolean.valueOf(chat.forum), Boolean.valueOf(chat.forum_tabs), Boolean.valueOf(chat.forum_sidebar));
                return;
            case 4:
                yg7Var.g5(null);
                yg7Var.getNotificationCenter().k(352, Long.valueOf(chat.id), Boolean.valueOf(chat.collapsed_in_dialogs));
                yg7Var.getNotificationCenter().k(3, new Object[0]);
                return;
            default:
                yg7Var.g(chat);
                return;
        }
    }
}

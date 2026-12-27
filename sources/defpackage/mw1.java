package defpackage;

import org.telegram.tgnet.TLRPC;
public final class mw1 implements Runnable {
    public final byte a;
    public final bx1 b;
    public final TLRPC.Chat c;

    public mw1(bx1 bx1Var, TLRPC.Chat chat, byte b) {
        this.a = b;
        this.b = bx1Var;
        this.c = chat;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.c;
        bx1 bx1Var = this.b;
        switch (b) {
            case 0:
                x51.b0(bx1Var.a).Q(2131623990, 36, qo6.a0(null, null, 2131742182, chat.title)).k(true);
                return;
            case 1:
                bx1Var.k(chat);
                return;
            case 2:
                bx1Var.a(chat);
                return;
            default:
                bx1Var.a.La(chat);
                return;
        }
    }
}

package defpackage;

import org.telegram.tgnet.TLRPC;
public final class tw1 implements Runnable {
    public final byte a;
    public final ix1 b;
    public final TLRPC.Chat c;

    public tw1(ix1 ix1Var, TLRPC.Chat chat, byte b) {
        this.a = b;
        this.b = ix1Var;
        this.c = chat;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.c;
        ix1 ix1Var = this.b;
        switch (b) {
            case 0:
                d61.b0(ix1Var.a).Q(2131623990, 36, xo6.a0(null, null, 2131742179, chat.title)).k(true);
                return;
            case 1:
                ix1Var.l(chat);
                return;
            case 2:
                ix1Var.a(chat);
                return;
            default:
                ix1Var.a.Ha(chat);
                return;
        }
    }
}

package defpackage;

import org.telegram.tgnet.TLRPC;
public final class dv1 implements Runnable {
    public final byte a;
    public final rv1 b;
    public final TLRPC.Chat c;

    public dv1(rv1 rv1Var, TLRPC.Chat chat, byte b) {
        this.a = b;
        this.b = rv1Var;
        this.c = chat;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.c;
        rv1 rv1Var = this.b;
        switch (b) {
            case 0:
                m41.b0(rv1Var.a).Q(2131623990, 36, jh6.a0(null, null, 2131742313, chat.title)).k(true);
                return;
            case 1:
                rv1Var.l(chat);
                return;
            case 2:
                rv1Var.a(chat);
                return;
            default:
                rv1Var.a.Ba(chat);
                return;
        }
    }
}

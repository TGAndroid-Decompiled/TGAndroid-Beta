package defpackage;

import org.telegram.tgnet.TLRPC;
public final class vu1 implements Runnable {
    public final byte a;
    public final jv1 b;
    public final TLRPC.Chat c;

    public vu1(jv1 jv1Var, TLRPC.Chat chat, byte b) {
        this.a = b;
        this.b = jv1Var;
        this.c = chat;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.c;
        jv1 jv1Var = this.b;
        switch (b) {
            case 0:
                d41.b0(jv1Var.a).Q(2131623990, 36, nd6.a0(null, null, 2131742435, chat.title)).k(true);
                return;
            case 1:
                jv1Var.n(chat);
                return;
            case 2:
                jv1Var.a(chat);
                return;
            default:
                jv1Var.a.Ba(chat);
                return;
        }
    }
}

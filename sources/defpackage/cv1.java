package defpackage;

import org.telegram.tgnet.TLRPC;
public final class cv1 implements Runnable {
    public final byte a;
    public final qv1 b;
    public final TLRPC.Chat c;

    public cv1(qv1 qv1Var, TLRPC.Chat chat, byte b) {
        this.a = b;
        this.b = qv1Var;
        this.c = chat;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.c;
        qv1 qv1Var = this.b;
        switch (b) {
            case 0:
                m41.b0(qv1Var.a).Q(2131623990, 36, fi6.a0(null, null, 2131742293, chat.title)).k(true);
                return;
            case 1:
                qv1Var.i(chat);
                return;
            case 2:
                qv1Var.a(chat);
                return;
            default:
                qv1Var.a.xa(chat);
                return;
        }
    }
}

package defpackage;

import org.telegram.tgnet.TLRPC;
public final class rw1 implements Runnable {
    public final byte a;
    public final gx1 b;
    public final TLRPC.Chat c;

    public rw1(gx1 gx1Var, TLRPC.Chat chat, byte b) {
        this.a = b;
        this.b = gx1Var;
        this.c = chat;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.c;
        gx1 gx1Var = this.b;
        switch (b) {
            case 0:
                b61.b0(gx1Var.a).Q(2131623990, 36, uo6.a0(null, null, 2131742182, chat.title)).k(true);
                return;
            case 1:
                gx1Var.l(chat);
                return;
            case 2:
                gx1Var.a(chat);
                return;
            default:
                gx1Var.a.Ia(chat);
                return;
        }
    }
}

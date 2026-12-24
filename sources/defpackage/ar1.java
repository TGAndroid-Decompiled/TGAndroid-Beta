package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ar1 implements Runnable {
    public final byte a;
    public final yx1 b;
    public final TLRPC.User c;

    public ar1(yx1 yx1Var, TLRPC.User user, byte b) {
        this.a = b;
        this.b = yx1Var;
        this.c = user;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.User user = this.c;
        yx1 yx1Var = this.b;
        switch (b) {
            case 0:
                yx1Var.presentFragment(yx1.na(user.id));
                return;
            default:
                yx1Var.Ja(user);
                return;
        }
    }
}

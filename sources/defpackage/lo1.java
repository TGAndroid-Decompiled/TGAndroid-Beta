package defpackage;

import org.telegram.tgnet.TLRPC;
public final class lo1 implements Runnable {
    public final byte a;
    public final cw1 b;
    public final TLRPC.User c;

    public lo1(cw1 cw1Var, TLRPC.User user, byte b) {
        this.a = b;
        this.b = cw1Var;
        this.c = user;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.User user = this.c;
        cw1 cw1Var = this.b;
        switch (b) {
            case 0:
                cw1Var.presentFragment(cw1.ga(user.id));
                return;
            default:
                cw1Var.Ca(user);
                return;
        }
    }
}

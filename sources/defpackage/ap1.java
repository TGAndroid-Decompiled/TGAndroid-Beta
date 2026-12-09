package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ap1 implements Runnable {
    public final byte a;
    public final kw1 b;
    public final TLRPC.User c;

    public ap1(kw1 kw1Var, TLRPC.User user, byte b) {
        this.a = b;
        this.b = kw1Var;
        this.c = user;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.User user = this.c;
        kw1 kw1Var = this.b;
        switch (b) {
            case 0:
                kw1Var.presentFragment(kw1.ga(user.id));
                return;
            default:
                kw1Var.Ca(user);
                return;
        }
    }
}

package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ko1 implements Runnable {
    public final byte a;
    public final ov1 b;
    public final TLRPC.User c;

    public ko1(ov1 ov1Var, TLRPC.User user, byte b) {
        this.a = b;
        this.b = ov1Var;
        this.c = user;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.User user = this.c;
        ov1 ov1Var = this.b;
        switch (b) {
            case 0:
                ov1Var.presentFragment(ov1.ga(user.id));
                return;
            default:
                ov1Var.Ca(user);
                return;
        }
    }
}

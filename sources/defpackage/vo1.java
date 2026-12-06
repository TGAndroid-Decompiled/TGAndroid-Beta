package defpackage;

import org.telegram.tgnet.TLRPC;
public final class vo1 implements Runnable {
    public final byte a;
    public final gw1 b;
    public final TLRPC.User c;

    public vo1(gw1 gw1Var, TLRPC.User user, byte b) {
        this.a = b;
        this.b = gw1Var;
        this.c = user;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.User user = this.c;
        gw1 gw1Var = this.b;
        switch (b) {
            case 0:
                gw1Var.presentFragment(gw1.ga(user.id));
                return;
            default:
                gw1Var.Ca(user);
                return;
        }
    }
}

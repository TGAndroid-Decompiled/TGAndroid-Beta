package defpackage;

import org.telegram.tgnet.TLRPC;
public final class bq1 implements Runnable {
    public final byte a;
    public final zw1 b;
    public final TLRPC.User c;

    public bq1(zw1 zw1Var, TLRPC.User user, byte b) {
        this.a = b;
        this.b = zw1Var;
        this.c = user;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.User user = this.c;
        zw1 zw1Var = this.b;
        switch (b) {
            case 0:
                zw1Var.presentFragment(zw1.ka(user.id));
                return;
            default:
                zw1Var.Ga(user);
                return;
        }
    }
}

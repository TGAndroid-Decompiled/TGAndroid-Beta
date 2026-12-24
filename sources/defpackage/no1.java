package defpackage;

import org.telegram.tgnet.TLRPC;
public final class no1 implements Runnable {
    public final byte a;
    public final zv1 b;
    public final TLRPC.User c;

    public no1(zv1 zv1Var, TLRPC.User user, byte b) {
        this.a = b;
        this.b = zv1Var;
        this.c = user;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.User user = this.c;
        zv1 zv1Var = this.b;
        switch (b) {
            case 0:
                zv1Var.presentFragment(zv1.fa(user.id));
                return;
            default:
                zv1Var.Ba(user);
                return;
        }
    }
}

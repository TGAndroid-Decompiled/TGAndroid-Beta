package defpackage;

import org.telegram.tgnet.TLRPC;
public final class uq1 implements Runnable {
    public final byte a;
    public final rx1 b;
    public final TLRPC.User c;

    public uq1(rx1 rx1Var, TLRPC.User user, byte b) {
        this.a = b;
        this.b = rx1Var;
        this.c = user;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.User user = this.c;
        rx1 rx1Var = this.b;
        switch (b) {
            case 0:
                rx1Var.presentFragment(rx1.ra(user.id));
                return;
            default:
                rx1Var.Na(user);
                return;
        }
    }
}

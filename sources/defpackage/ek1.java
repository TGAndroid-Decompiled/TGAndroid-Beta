package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
public final class ek1 implements Runnable {
    public final byte a;
    public final zk1 b;

    public ek1(zk1 zk1Var, byte b) {
        this.a = b;
        this.b = zk1Var;
    }

    @Override
    public final void run() {
        boolean z;
        byte b = this.a;
        boolean z2 = false;
        zk1 zk1Var = this.b;
        switch (b) {
            case 0:
                f21.u(zk1Var.getContext(), fj6.M0(2131748005, null));
                return;
            case 1:
                f21.u(zk1Var.getContext(), fj6.M0(2131747971, null));
                return;
            case 2:
                l8f l8fVar = zk1Var.a1;
                if (l8fVar != null) {
                    boolean z3 = zk1Var.i0;
                    if (zk1Var.U0 != -1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    f8f f8fVar = l8fVar.j3;
                    if (z == zk1Var.d1.a()) {
                        z2 = true;
                    }
                    f8fVar.O(z2);
                    if (z3 && zk1Var.U0 != -1) {
                        zk1Var.a();
                        return;
                    }
                    return;
                }
                return;
            case 3:
                zk1Var.n1 = zk1Var.m1;
                return;
            case 4:
                zk1Var.b1.setVisibility(8);
                return;
            case 5:
                zk1Var.M0.setLoading(false);
                return;
            case 6:
                zk1Var.b1.setVisibility(8);
                return;
            default:
                int i = zk1Var.r0;
                nm.r(zk1Var.v1);
                if (zk1Var.m1 != zk1Var.n1) {
                    ?? tLMethod = new TLMethod();
                    tLMethod.channel = mk7.w1(i).j1(-zk1Var.s0);
                    tLMethod.restricted = zk1Var.m1;
                    ConnectionsManager.getInstance(i).sendRequest(tLMethod, new ik1(zk1Var, (byte) 0));
                    return;
                }
                return;
        }
    }
}

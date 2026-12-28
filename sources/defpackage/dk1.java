package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
public final class dk1 implements Runnable {
    public final byte a;
    public final yk1 b;

    public dk1(yk1 yk1Var, byte b) {
        this.a = b;
        this.b = yk1Var;
    }

    @Override
    public final void run() {
        boolean z;
        byte b = this.a;
        boolean z2 = false;
        yk1 yk1Var = this.b;
        switch (b) {
            case 0:
                e21.u(yk1Var.getContext(), ki6.M0(2131748038, null));
                return;
            case 1:
                e21.u(yk1Var.getContext(), ki6.M0(2131748004, null));
                return;
            case 2:
                t4f t4fVar = yk1Var.a1;
                if (t4fVar != null) {
                    boolean z3 = yk1Var.i0;
                    if (yk1Var.U0 != -1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    o4f o4fVar = t4fVar.j3;
                    if (z == yk1Var.d1.a()) {
                        z2 = true;
                    }
                    o4fVar.O(z2);
                    if (z3 && yk1Var.U0 != -1) {
                        yk1Var.a();
                        return;
                    }
                    return;
                }
                return;
            case 3:
                yk1Var.n1 = yk1Var.m1;
                return;
            case 4:
                yk1Var.b1.setVisibility(8);
                return;
            case 5:
                yk1Var.M0.setLoading(false);
                return;
            case 6:
                yk1Var.b1.setVisibility(8);
                return;
            default:
                int i = yk1Var.r0;
                nm.r(yk1Var.v1);
                if (yk1Var.m1 != yk1Var.n1) {
                    ?? tLMethod = new TLMethod();
                    tLMethod.channel = gj7.w1(i).j1(-yk1Var.s0);
                    tLMethod.restricted = yk1Var.m1;
                    ConnectionsManager.getInstance(i).sendRequest(tLMethod, new hk1(yk1Var, (byte) 0));
                    return;
                }
                return;
        }
    }
}

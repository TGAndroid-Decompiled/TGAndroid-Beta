package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
public final class mj1 implements Runnable {
    public final byte a;
    public final gk1 b;

    public mj1(gk1 gk1Var, byte b) {
        this.a = b;
        this.b = gk1Var;
    }

    @Override
    public final void run() {
        boolean z;
        byte b = this.a;
        boolean z2 = false;
        gk1 gk1Var = this.b;
        switch (b) {
            case 0:
                j4h.u(gk1Var.getContext(), rf6.M0(2131748005, null));
                return;
            case 1:
                j4h.u(gk1Var.getContext(), rf6.M0(2131747971, null));
                return;
            case 2:
                pgf pgfVar = gk1Var.a1;
                if (pgfVar != null) {
                    boolean z3 = gk1Var.i0;
                    if (gk1Var.U0 != -1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    kgf kgfVar = pgfVar.j3;
                    if (z == gk1Var.d1.a()) {
                        z2 = true;
                    }
                    kgfVar.O(z2);
                    if (z3 && gk1Var.U0 != -1) {
                        gk1Var.a();
                        return;
                    }
                    return;
                }
                return;
            case 3:
                int i = gk1Var.r0;
                pm.r(gk1Var.v1);
                if (gk1Var.m1 != gk1Var.n1) {
                    ?? tLMethod = new TLMethod();
                    tLMethod.channel = gg7.w1(i).j1(-gk1Var.s0);
                    tLMethod.restricted = gk1Var.m1;
                    ConnectionsManager.getInstance(i).sendRequest(tLMethod, new qj1(gk1Var, (byte) 0));
                    return;
                }
                return;
            case 4:
                gk1Var.n1 = gk1Var.m1;
                return;
            case 5:
                gk1Var.b1.setVisibility(8);
                return;
            case 6:
                gk1Var.M0.setLoading(false);
                return;
            default:
                gk1Var.b1.setVisibility(8);
                return;
        }
    }
}

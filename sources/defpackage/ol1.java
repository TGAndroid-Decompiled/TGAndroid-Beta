package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
public final class ol1 implements Runnable {
    public final byte a;
    public final jm1 b;

    public ol1(jm1 jm1Var, byte b) {
        this.a = b;
        this.b = jm1Var;
    }

    @Override
    public final void run() {
        boolean z;
        byte b = this.a;
        boolean z2 = false;
        jm1 jm1Var = this.b;
        switch (b) {
            case 0:
                g31.u(jm1Var.getContext(), qo6.M0(2131748038, null));
                return;
            case 1:
                g31.u(jm1Var.getContext(), qo6.M0(2131748004, null));
                return;
            case 2:
                cee ceeVar = jm1Var.a1;
                if (ceeVar != null) {
                    boolean z3 = jm1Var.i0;
                    if (jm1Var.U0 != -1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    wde wdeVar = ceeVar.j3;
                    if (z == jm1Var.d1.a()) {
                        z2 = true;
                    }
                    wdeVar.O(z2);
                    if (z3 && jm1Var.U0 != -1) {
                        jm1Var.a();
                        return;
                    }
                    return;
                }
                return;
            case 3:
                jm1Var.n1 = jm1Var.m1;
                return;
            case 4:
                jm1Var.M0.setLoading(false);
                return;
            case 5:
                jm1Var.b1.setVisibility(8);
                return;
            case 6:
                jm1Var.b1.setVisibility(8);
                return;
            default:
                int i = jm1Var.r0;
                an.r(jm1Var.v1);
                if (jm1Var.m1 != jm1Var.n1) {
                    ?? tLMethod = new TLMethod();
                    tLMethod.channel = kq7.w1(i).j1(-jm1Var.s0);
                    tLMethod.restricted = jm1Var.m1;
                    ConnectionsManager.getInstance(i).sendRequest(tLMethod, new sl1(jm1Var, (byte) 0));
                    return;
                }
                return;
        }
    }
}

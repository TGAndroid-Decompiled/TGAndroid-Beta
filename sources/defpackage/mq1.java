package defpackage;

import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.l;
public final class mq1 implements Runnable {
    public final byte a = 0;
    public final rx1 b;
    public final boolean c;
    public final long d;

    public mq1(rx1 rx1Var, long j, boolean z) {
        this.b = rx1Var;
        this.d = j;
        this.c = z;
    }

    @Override
    public final void run() {
        long j;
        long j2;
        byte b = this.a;
        long j3 = this.d;
        boolean z = this.c;
        rx1 rx1Var = this.b;
        switch (b) {
            case 0:
                rx1Var.A9(j3, z);
                return;
            default:
                eu1 eu1Var = rx1Var.e0;
                if (eu1Var != null) {
                    MediaController x = MediaController.x();
                    if (!eu1Var.Q2 && !eu1Var.x3 && x.I() && !x.J() && x.i1 == eu1Var.y3) {
                        eu1Var.g1 = false;
                        vz1 vz1Var = eu1Var.f1;
                        if (vz1Var != null) {
                            vz1Var.j(f22.a, false);
                        }
                        eu1Var.A4 = true;
                        eu1Var.x3 = true;
                        t12 t12Var = eu1Var.R3;
                        if (t12Var != null) {
                            t12Var.m0(1);
                        }
                        eu1Var.K2(0, true);
                        if (z) {
                            eu1Var.S = true;
                            l lVar = eu1Var.G2;
                            if (lVar != null) {
                                lVar.H.f(1, true, false);
                            }
                            q57 e0 = q57.e0(eu1Var.U);
                            long j4 = eu1Var.I3;
                            rx1 rx1Var2 = eu1Var.H3;
                            if (rx1Var2 != null && rx1Var2.B4) {
                                j2 = rx1Var2.c();
                            } else {
                                j2 = 0;
                            }
                            e0.i2(j4, j2, true);
                        }
                        if (j3 > 0) {
                            j = System.currentTimeMillis() - j3;
                        } else {
                            j = x.l1;
                        }
                        eu1Var.a2 = j;
                        c22 c22Var = eu1Var.c1;
                        if (c22Var != null) {
                            c22Var.b(j);
                        }
                        eu1Var.m5 = true;
                        eu1Var.t2();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public mq1(rx1 rx1Var, boolean z, long j) {
        this.b = rx1Var;
        this.c = z;
        this.d = j;
    }
}

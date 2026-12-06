package defpackage;

import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.l;
public final class cp1 implements Runnable {
    public final byte a = 0;
    public final gw1 b;
    public final boolean c;
    public final long d;

    public cp1(gw1 gw1Var, long j, boolean z) {
        this.b = gw1Var;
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
        gw1 gw1Var = this.b;
        switch (b) {
            case 0:
                gw1Var.p9(j3, z);
                return;
            default:
                ts1 ts1Var = gw1Var.a0;
                if (ts1Var != null) {
                    MediaController z2 = MediaController.z();
                    if (!ts1Var.N2 && !ts1Var.u3 && z2.I() && !z2.J() && z2.h1 == ts1Var.v3) {
                        ts1Var.d1 = false;
                        gy1 gy1Var = ts1Var.c1;
                        if (gy1Var != null) {
                            gy1Var.j(m02.a, false);
                        }
                        ts1Var.x4 = true;
                        ts1Var.u3 = true;
                        e02 e02Var = ts1Var.O3;
                        if (e02Var != null) {
                            e02Var.C0(1);
                        }
                        ts1Var.B2(0, true);
                        if (z) {
                            ts1Var.P = true;
                            l lVar = ts1Var.D2;
                            if (lVar != null) {
                                lVar.E.f(1, true, false);
                            }
                            yw6 d0 = yw6.d0(ts1Var.R);
                            long j4 = ts1Var.F3;
                            gw1 gw1Var2 = ts1Var.E3;
                            if (gw1Var2 != null && gw1Var2.x4) {
                                j2 = gw1Var2.c();
                            } else {
                                j2 = 0;
                            }
                            d0.h2(j4, j2, true);
                        }
                        if (j3 > 0) {
                            j = System.currentTimeMillis() - j3;
                        } else {
                            j = z2.l1;
                        }
                        ts1Var.X1 = j;
                        k02 k02Var = ts1Var.Z0;
                        if (k02Var != null) {
                            k02Var.a(j);
                        }
                        ts1Var.j5 = true;
                        ts1Var.m2();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public cp1(gw1 gw1Var, boolean z, long j) {
        this.b = gw1Var;
        this.c = z;
        this.d = j;
    }
}

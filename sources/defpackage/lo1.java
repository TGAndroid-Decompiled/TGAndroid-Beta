package defpackage;

import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.l;
public final class lo1 implements Runnable {
    public final byte a = 0;
    public final zv1 b;
    public final boolean c;
    public final long d;

    public lo1(zv1 zv1Var, long j, boolean z) {
        this.b = zv1Var;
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
        zv1 zv1Var = this.b;
        switch (b) {
            case 0:
                zv1Var.q9(j3, z);
                return;
            default:
                ns1 ns1Var = zv1Var.a0;
                if (ns1Var != null) {
                    MediaController z2 = MediaController.z();
                    if (!ns1Var.N2 && !ns1Var.u3 && z2.I() && !z2.J() && z2.h1 == ns1Var.v3) {
                        ns1Var.d1 = false;
                        ay1 ay1Var = ns1Var.c1;
                        if (ay1Var != null) {
                            ay1Var.j(f02.a, false);
                        }
                        ns1Var.x4 = true;
                        ns1Var.u3 = true;
                        xz1 xz1Var = ns1Var.O3;
                        if (xz1Var != null) {
                            xz1Var.v0(1);
                        }
                        ns1Var.H2(0, true);
                        if (z) {
                            ns1Var.P = true;
                            l lVar = ns1Var.D2;
                            if (lVar != null) {
                                lVar.E.f(1, true, false);
                            }
                            iu6 d0 = iu6.d0(ns1Var.R);
                            long j4 = ns1Var.F3;
                            zv1 zv1Var2 = ns1Var.E3;
                            if (zv1Var2 != null && zv1Var2.x4) {
                                j2 = zv1Var2.c();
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
                        ns1Var.X1 = j;
                        d02 d02Var = ns1Var.Z0;
                        if (d02Var != null) {
                            d02Var.a(j);
                        }
                        ns1Var.j5 = true;
                        ns1Var.q2();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public lo1(zv1 zv1Var, boolean z, long j) {
        this.b = zv1Var;
        this.c = z;
        this.d = j;
    }
}

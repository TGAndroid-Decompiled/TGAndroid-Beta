package defpackage;

import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.l;
public final class cp1 implements Runnable {
    public final byte a = 0;
    public final yv1 b;
    public final boolean c;
    public final long d;

    public cp1(yv1 yv1Var, long j, boolean z) {
        this.b = yv1Var;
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
        yv1 yv1Var = this.b;
        switch (b) {
            case 0:
                yv1Var.A9(j3, z);
                return;
            default:
                ts1 ts1Var = yv1Var.e0;
                if (ts1Var != null) {
                    MediaController x = MediaController.x();
                    if (!ts1Var.Q2 && !ts1Var.x3 && x.I() && !x.J() && x.i1 == ts1Var.y3) {
                        ts1Var.g1 = false;
                        by1 by1Var = ts1Var.f1;
                        if (by1Var != null) {
                            by1Var.j(l02.a, false);
                        }
                        ts1Var.A4 = true;
                        ts1Var.x3 = true;
                        zz1 zz1Var = ts1Var.R3;
                        if (zz1Var != null) {
                            zz1Var.f0(1);
                        }
                        ts1Var.K2(0, true);
                        if (z) {
                            ts1Var.S = true;
                            l lVar = ts1Var.G2;
                            if (lVar != null) {
                                lVar.H.f(1, true, false);
                            }
                            zz6 e0 = zz6.e0(ts1Var.U);
                            long j4 = ts1Var.I3;
                            yv1 yv1Var2 = ts1Var.H3;
                            if (yv1Var2 != null && yv1Var2.B4) {
                                j2 = yv1Var2.b();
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
                        ts1Var.a2 = j;
                        i02 i02Var = ts1Var.c1;
                        if (i02Var != null) {
                            i02Var.b(j);
                        }
                        ts1Var.m5 = true;
                        ts1Var.t2();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public cp1(yv1 yv1Var, boolean z, long j) {
        this.b = yv1Var;
        this.c = z;
        this.d = j;
    }
}

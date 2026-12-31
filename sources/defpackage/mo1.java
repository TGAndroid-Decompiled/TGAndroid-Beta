package defpackage;

import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.l;
public final class mo1 implements Runnable {
    public final byte a = 0;
    public final wu1 b;
    public final boolean c;
    public final long d;

    public mo1(wu1 wu1Var, long j, boolean z) {
        this.b = wu1Var;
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
        wu1 wu1Var = this.b;
        switch (b) {
            case 0:
                wu1Var.A9(j3, z);
                return;
            default:
                xr1 xr1Var = wu1Var.e0;
                if (xr1Var != null) {
                    MediaController x = MediaController.x();
                    if (!xr1Var.Q2 && !xr1Var.x3 && x.I() && !x.J() && x.i1 == xr1Var.y3) {
                        xr1Var.g1 = false;
                        ax1 ax1Var = xr1Var.f1;
                        if (ax1Var != null) {
                            ax1Var.j(hz1.a, false);
                        }
                        xr1Var.A4 = true;
                        xr1Var.x3 = true;
                        vy1 vy1Var = xr1Var.R3;
                        if (vy1Var != null) {
                            vy1Var.m0(1);
                        }
                        xr1Var.L2(0, true);
                        if (z) {
                            xr1Var.S = true;
                            l lVar = xr1Var.G2;
                            if (lVar != null) {
                                lVar.H.f(1, true, false);
                            }
                            cw6 e0 = cw6.e0(xr1Var.U);
                            long j4 = xr1Var.I3;
                            wu1 wu1Var2 = xr1Var.H3;
                            if (wu1Var2 != null && wu1Var2.B4) {
                                j2 = wu1Var2.b();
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
                        xr1Var.a2 = j;
                        ez1 ez1Var = xr1Var.c1;
                        if (ez1Var != null) {
                            ez1Var.b(j);
                        }
                        xr1Var.m5 = true;
                        xr1Var.u2();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public mo1(wu1 wu1Var, boolean z, long j) {
        this.b = wu1Var;
        this.c = z;
        this.d = j;
    }
}

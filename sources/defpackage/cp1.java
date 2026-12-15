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
                gw1Var.m9(j3, z);
                return;
            default:
                ws1 ws1Var = gw1Var.a0;
                if (ws1Var != null) {
                    MediaController y = MediaController.y();
                    if (!ws1Var.N2 && !ws1Var.u3 && y.I() && !y.J() && y.f1 == ws1Var.v3) {
                        ws1Var.d1 = false;
                        hy1 hy1Var = ws1Var.c1;
                        if (hy1Var != null) {
                            hy1Var.j(n02.a, false);
                        }
                        ws1Var.x4 = true;
                        ws1Var.u3 = true;
                        e02 e02Var = ws1Var.O3;
                        if (e02Var != null) {
                            e02Var.m0(1);
                        }
                        ws1Var.B2(0, true);
                        if (z) {
                            ws1Var.P = true;
                            l lVar = ws1Var.D2;
                            if (lVar != null) {
                                lVar.E.f(1, true, false);
                            }
                            sy6 d0 = sy6.d0(ws1Var.R);
                            long j4 = ws1Var.F3;
                            gw1 gw1Var2 = ws1Var.E3;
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
                            j = y.i1;
                        }
                        ws1Var.X1 = j;
                        l02 l02Var = ws1Var.Z0;
                        if (l02Var != null) {
                            l02Var.a(j);
                        }
                        ws1Var.j5 = true;
                        ws1Var.m2();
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

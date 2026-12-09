package defpackage;

import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.l;
public final class hp1 implements Runnable {
    public final byte a = 0;
    public final kw1 b;
    public final boolean c;
    public final long d;

    public hp1(kw1 kw1Var, long j, boolean z) {
        this.b = kw1Var;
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
        kw1 kw1Var = this.b;
        switch (b) {
            case 0:
                kw1Var.p9(j3, z);
                return;
            default:
                ys1 ys1Var = kw1Var.a0;
                if (ys1Var != null) {
                    MediaController z2 = MediaController.z();
                    if (!ys1Var.N2 && !ys1Var.u3 && z2.I() && !z2.J() && z2.h1 == ys1Var.v3) {
                        ys1Var.d1 = false;
                        ly1 ly1Var = ys1Var.c1;
                        if (ly1Var != null) {
                            ly1Var.j(q02.a, false);
                        }
                        ys1Var.x4 = true;
                        ys1Var.u3 = true;
                        i02 i02Var = ys1Var.O3;
                        if (i02Var != null) {
                            i02Var.A0(1);
                        }
                        ys1Var.B2(0, true);
                        if (z) {
                            ys1Var.P = true;
                            l lVar = ys1Var.D2;
                            if (lVar != null) {
                                lVar.E.f(1, true, false);
                            }
                            dy6 d0 = dy6.d0(ys1Var.R);
                            long j4 = ys1Var.F3;
                            kw1 kw1Var2 = ys1Var.E3;
                            if (kw1Var2 != null && kw1Var2.x4) {
                                j2 = kw1Var2.c();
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
                        ys1Var.X1 = j;
                        o02 o02Var = ys1Var.Z0;
                        if (o02Var != null) {
                            o02Var.a(j);
                        }
                        ys1Var.j5 = true;
                        ys1Var.m2();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public hp1(kw1 kw1Var, boolean z, long j) {
        this.b = kw1Var;
        this.c = z;
        this.d = j;
    }
}

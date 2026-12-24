package defpackage;

import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.l;
public final class sq1 implements Runnable {
    public final byte a = 0;
    public final yx1 b;
    public final boolean c;
    public final long d;

    public sq1(yx1 yx1Var, long j, boolean z) {
        this.b = yx1Var;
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
        yx1 yx1Var = this.b;
        switch (b) {
            case 0:
                yx1Var.w9(j3, z);
                return;
            default:
                lu1 lu1Var = yx1Var.e0;
                if (lu1Var != null) {
                    MediaController x = MediaController.x();
                    if (!lu1Var.Q2 && !lu1Var.x3 && x.I() && !x.J() && x.i1 == lu1Var.y3) {
                        lu1Var.g1 = false;
                        c02 c02Var = lu1Var.f1;
                        if (c02Var != null) {
                            c02Var.j(m22.a, false);
                        }
                        lu1Var.A4 = true;
                        lu1Var.x3 = true;
                        a22 a22Var = lu1Var.R3;
                        if (a22Var != null) {
                            a22Var.v0(1);
                        }
                        lu1Var.K2(0, true);
                        if (z) {
                            lu1Var.S = true;
                            l lVar = lu1Var.G2;
                            if (lVar != null) {
                                lVar.H.f(1, true, false);
                            }
                            x57 e0 = x57.e0(lu1Var.U);
                            long j4 = lu1Var.I3;
                            yx1 yx1Var2 = lu1Var.H3;
                            if (yx1Var2 != null && yx1Var2.B4) {
                                j2 = yx1Var2.c();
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
                        lu1Var.a2 = j;
                        j22 j22Var = lu1Var.c1;
                        if (j22Var != null) {
                            j22Var.b(j);
                        }
                        lu1Var.m5 = true;
                        lu1Var.t2();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public sq1(yx1 yx1Var, boolean z, long j) {
        this.b = yx1Var;
        this.c = z;
        this.d = j;
    }
}

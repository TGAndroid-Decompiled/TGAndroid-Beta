package defpackage;

import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.l;
public final class qq1 implements Runnable {
    public final byte a = 0;
    public final wx1 b;
    public final boolean c;
    public final long d;

    public qq1(wx1 wx1Var, long j, boolean z) {
        this.b = wx1Var;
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
        wx1 wx1Var = this.b;
        switch (b) {
            case 0:
                wx1Var.x9(j3, z);
                return;
            default:
                ju1 ju1Var = wx1Var.e0;
                if (ju1Var != null) {
                    MediaController x = MediaController.x();
                    if (!ju1Var.Q2 && !ju1Var.x3 && x.I() && !x.J() && x.i1 == ju1Var.y3) {
                        ju1Var.g1 = false;
                        a02 a02Var = ju1Var.f1;
                        if (a02Var != null) {
                            a02Var.j(k22.a, false);
                        }
                        ju1Var.A4 = true;
                        ju1Var.x3 = true;
                        y12 y12Var = ju1Var.R3;
                        if (y12Var != null) {
                            y12Var.u0(1);
                        }
                        ju1Var.K2(0, true);
                        if (z) {
                            ju1Var.S = true;
                            l lVar = ju1Var.G2;
                            if (lVar != null) {
                                lVar.H.f(1, true, false);
                            }
                            i57 e0 = i57.e0(ju1Var.U);
                            long j4 = ju1Var.I3;
                            wx1 wx1Var2 = ju1Var.H3;
                            if (wx1Var2 != null && wx1Var2.B4) {
                                j2 = wx1Var2.c();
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
                        ju1Var.a2 = j;
                        h22 h22Var = ju1Var.c1;
                        if (h22Var != null) {
                            h22Var.b(j);
                        }
                        ju1Var.m5 = true;
                        ju1Var.t2();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public qq1(wx1 wx1Var, boolean z, long j) {
        this.b = wx1Var;
        this.c = z;
        this.d = j;
    }
}

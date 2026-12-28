package defpackage;

import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.l;
public final class gp1 implements Runnable {
    public final byte a = 0;
    public final yv1 b;
    public final boolean c;
    public final long d;

    public gp1(yv1 yv1Var, long j, boolean z) {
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
                rs1 rs1Var = yv1Var.e0;
                if (rs1Var != null) {
                    MediaController x = MediaController.x();
                    if (!rs1Var.Q2 && !rs1Var.x3 && x.I() && !x.J() && x.i1 == rs1Var.y3) {
                        rs1Var.g1 = false;
                        ay1 ay1Var = rs1Var.f1;
                        if (ay1Var != null) {
                            ay1Var.j(k02.a, false);
                        }
                        rs1Var.A4 = true;
                        rs1Var.x3 = true;
                        yz1 yz1Var = rs1Var.R3;
                        if (yz1Var != null) {
                            yz1Var.a0(1);
                        }
                        rs1Var.K2(0, true);
                        if (z) {
                            rs1Var.S = true;
                            l lVar = rs1Var.G2;
                            if (lVar != null) {
                                lVar.H.f(1, true, false);
                            }
                            sy6 e0 = sy6.e0(rs1Var.U);
                            long j4 = rs1Var.I3;
                            yv1 yv1Var2 = rs1Var.H3;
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
                        rs1Var.a2 = j;
                        h02 h02Var = rs1Var.c1;
                        if (h02Var != null) {
                            h02Var.b(j);
                        }
                        rs1Var.m5 = true;
                        rs1Var.t2();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public gp1(yv1 yv1Var, boolean z, long j) {
        this.b = yv1Var;
        this.c = z;
        this.d = j;
    }
}

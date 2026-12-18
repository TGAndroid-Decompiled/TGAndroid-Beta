package defpackage;

import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.l;
public final class vp1 implements Runnable {
    public final byte a = 0;
    public final zw1 b;
    public final boolean c;
    public final long d;

    public vp1(zw1 zw1Var, long j, boolean z) {
        this.b = zw1Var;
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
        zw1 zw1Var = this.b;
        switch (b) {
            case 0:
                zw1Var.t9(j3, z);
                return;
            default:
                ot1 ot1Var = zw1Var.d0;
                if (ot1Var != null) {
                    MediaController x = MediaController.x();
                    if (!ot1Var.Q2 && !ot1Var.x3 && x.I() && !x.J() && x.i1 == ot1Var.y3) {
                        ot1Var.g1 = false;
                        ez1 ez1Var = ot1Var.f1;
                        if (ez1Var != null) {
                            ez1Var.j(p12.a, false);
                        }
                        ot1Var.A4 = true;
                        ot1Var.x3 = true;
                        c12 c12Var = ot1Var.R3;
                        if (c12Var != null) {
                            c12Var.s0(1);
                        }
                        ot1Var.E2(0, true);
                        if (z) {
                            ot1Var.S = true;
                            l lVar = ot1Var.G2;
                            if (lVar != null) {
                                lVar.H.f(1, true, false);
                            }
                            l47 d0 = l47.d0(ot1Var.U);
                            long j4 = ot1Var.I3;
                            zw1 zw1Var2 = ot1Var.H3;
                            if (zw1Var2 != null && zw1Var2.A4) {
                                j2 = zw1Var2.c();
                            } else {
                                j2 = 0;
                            }
                            d0.h2(j4, j2, true);
                        }
                        if (j3 > 0) {
                            j = System.currentTimeMillis() - j3;
                        } else {
                            j = x.l1;
                        }
                        ot1Var.a2 = j;
                        m12 m12Var = ot1Var.c1;
                        if (m12Var != null) {
                            m12Var.b(j);
                        }
                        ot1Var.m5 = true;
                        ot1Var.p2();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public vp1(zw1 zw1Var, boolean z, long j) {
        this.b = zw1Var;
        this.c = z;
        this.d = j;
    }
}

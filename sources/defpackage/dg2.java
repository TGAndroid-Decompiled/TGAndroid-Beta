package defpackage;

import org.telegram.tgnet.TLRPC;
public final class dg2 implements byb {
    public final jg2 a;

    public dg2(jg2 jg2Var) {
        this.a = jg2Var;
    }

    @Override
    public final boolean b() {
        return this.a.C1;
    }

    @Override
    public final boolean h() {
        return true;
    }

    @Override
    public final void j(boolean z) {
        TLRPC.WallPaper wallPaper;
        jg2 jg2Var = this.a;
        gw1 gw1Var = jg2Var.q1;
        jg2Var.C1 = !jg2Var.C1;
        if (jg2Var.B1 != null) {
            jg2Var.E1 = true;
            gw1Var.w7 = true;
            if (jg2Var.E0()) {
                wallPaper = null;
            } else {
                wallPaper = jg2Var.n1.g;
            }
            TLRPC.WallPaper wallPaper2 = wallPaper;
            m14 m14Var = jg2Var.B1.a;
            boolean z2 = m14Var.a;
            ew1 ew1Var = jg2Var.n1;
            if (z2) {
                ew1Var.r(null, wallPaper2, z, Boolean.valueOf(jg2Var.C1), false);
            } else {
                ew1Var.r(m14Var, wallPaper2, z, Boolean.valueOf(jg2Var.C1), false);
            }
            gw1Var.w7 = false;
        }
    }
}

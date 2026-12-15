package defpackage;

import org.telegram.tgnet.TLRPC;
public final class pg2 implements h0c {
    public final vg2 a;

    public pg2(vg2 vg2Var) {
        this.a = vg2Var;
    }

    @Override
    public final void N(boolean z) {
        TLRPC.WallPaper wallPaper;
        vg2 vg2Var = this.a;
        gw1 gw1Var = vg2Var.q1;
        vg2Var.C1 = !vg2Var.C1;
        if (vg2Var.B1 != null) {
            vg2Var.E1 = true;
            gw1Var.w7 = true;
            if (vg2Var.E0()) {
                wallPaper = null;
            } else {
                wallPaper = vg2Var.n1.g;
            }
            TLRPC.WallPaper wallPaper2 = wallPaper;
            c24 c24Var = vg2Var.B1.a;
            boolean z2 = c24Var.a;
            ew1 ew1Var = vg2Var.n1;
            if (z2) {
                ew1Var.r(null, wallPaper2, z, Boolean.valueOf(vg2Var.C1), false);
            } else {
                ew1Var.r(c24Var, wallPaper2, z, Boolean.valueOf(vg2Var.C1), false);
            }
            gw1Var.w7 = false;
        }
    }

    @Override
    public final boolean a() {
        return this.a.C1;
    }

    @Override
    public final boolean p() {
        return true;
    }
}

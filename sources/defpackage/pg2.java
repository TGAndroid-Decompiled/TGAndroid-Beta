package defpackage;

import org.telegram.tgnet.TLRPC;
public final class pg2 implements c3c {
    public final vg2 a;

    public pg2(vg2 vg2Var) {
        this.a = vg2Var;
    }

    @Override
    public final boolean a() {
        return this.a.C1;
    }

    @Override
    public final boolean i() {
        return true;
    }

    @Override
    public final void n(boolean z) {
        TLRPC.WallPaper wallPaper;
        vg2 vg2Var = this.a;
        zv1 zv1Var = vg2Var.q1;
        vg2Var.C1 = !vg2Var.C1;
        if (vg2Var.B1 != null) {
            vg2Var.E1 = true;
            zv1Var.x7 = true;
            if (vg2Var.F0()) {
                wallPaper = null;
            } else {
                wallPaper = vg2Var.n1.g;
            }
            TLRPC.WallPaper wallPaper2 = wallPaper;
            e24 e24Var = vg2Var.B1.a;
            boolean z2 = e24Var.a;
            xv1 xv1Var = vg2Var.n1;
            if (z2) {
                xv1Var.q(null, wallPaper2, z, Boolean.valueOf(vg2Var.C1), false);
            } else {
                xv1Var.q(e24Var, wallPaper2, z, Boolean.valueOf(vg2Var.C1), false);
            }
            zv1Var.x7 = false;
        }
    }
}

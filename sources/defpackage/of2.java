package defpackage;

import org.telegram.tgnet.TLRPC;
public final class of2 implements ktb {
    public final uf2 a;

    public of2(uf2 uf2Var) {
        this.a = uf2Var;
    }

    @Override
    public final boolean a() {
        return this.a.G1;
    }

    @Override
    public final boolean s() {
        return true;
    }

    @Override
    public final void w(boolean z) {
        TLRPC.WallPaper wallPaper;
        uf2 uf2Var = this.a;
        zv1 zv1Var = uf2Var.u1;
        uf2Var.G1 = !uf2Var.G1;
        if (uf2Var.F1 != null) {
            uf2Var.I1 = true;
            zv1Var.w7 = true;
            if (uf2Var.K0()) {
                wallPaper = null;
            } else {
                wallPaper = uf2Var.r1.g;
            }
            TLRPC.WallPaper wallPaper2 = wallPaper;
            j04 j04Var = uf2Var.F1.a;
            boolean z2 = j04Var.a;
            xv1 xv1Var = uf2Var.r1;
            if (z2) {
                xv1Var.q(null, wallPaper2, z, Boolean.valueOf(uf2Var.G1), false);
            } else {
                xv1Var.q(j04Var, wallPaper2, z, Boolean.valueOf(uf2Var.G1), false);
            }
            zv1Var.w7 = false;
        }
    }
}

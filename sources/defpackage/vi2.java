package defpackage;

import org.telegram.tgnet.TLRPC;
public final class vi2 implements zac {
    public final cj2 a;

    public vi2(cj2 cj2Var) {
        this.a = cj2Var;
    }

    @Override
    public final boolean a() {
        return this.a.F1;
    }

    @Override
    public final boolean o() {
        return true;
    }

    @Override
    public final void u(boolean z) {
        TLRPC.WallPaper wallPaper;
        cj2 cj2Var = this.a;
        yx1 yx1Var = cj2Var.t1;
        cj2Var.F1 = !cj2Var.F1;
        if (cj2Var.E1 != null) {
            cj2Var.H1 = true;
            yx1Var.A7 = true;
            if (cj2Var.F0()) {
                wallPaper = null;
            } else {
                wallPaper = cj2Var.q1.g;
            }
            TLRPC.WallPaper wallPaper2 = wallPaper;
            h64 h64Var = cj2Var.E1.a;
            boolean z2 = h64Var.a;
            wx1 wx1Var = cj2Var.q1;
            if (z2) {
                wx1Var.s(null, wallPaper2, z, Boolean.valueOf(cj2Var.F1), false);
            } else {
                wx1Var.s(h64Var, wallPaper2, z, Boolean.valueOf(cj2Var.F1), false);
            }
            yx1Var.A7 = false;
        }
    }
}

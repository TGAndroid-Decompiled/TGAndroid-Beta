package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ti2 implements q9c {
    public final aj2 a;

    public ti2(aj2 aj2Var) {
        this.a = aj2Var;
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
        aj2 aj2Var = this.a;
        wx1 wx1Var = aj2Var.t1;
        aj2Var.F1 = !aj2Var.F1;
        if (aj2Var.E1 != null) {
            aj2Var.H1 = true;
            wx1Var.A7 = true;
            if (aj2Var.F0()) {
                wallPaper = null;
            } else {
                wallPaper = aj2Var.q1.g;
            }
            TLRPC.WallPaper wallPaper2 = wallPaper;
            f64 f64Var = aj2Var.E1.a;
            boolean z2 = f64Var.a;
            ux1 ux1Var = aj2Var.q1;
            if (z2) {
                ux1Var.s(null, wallPaper2, z, Boolean.valueOf(aj2Var.F1), false);
            } else {
                ux1Var.s(f64Var, wallPaper2, z, Boolean.valueOf(aj2Var.F1), false);
            }
            wx1Var.A7 = false;
        }
    }
}

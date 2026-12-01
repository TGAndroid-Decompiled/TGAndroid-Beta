package defpackage;

import org.telegram.tgnet.TLRPC;
public final class lf2 implements mvb {
    public final rf2 a;

    public lf2(rf2 rf2Var) {
        this.a = rf2Var;
    }

    @Override
    public final boolean A() {
        return true;
    }

    @Override
    public final void K(boolean z) {
        TLRPC.WallPaper wallPaper;
        rf2 rf2Var = this.a;
        ov1 ov1Var = rf2Var.q1;
        rf2Var.C1 = !rf2Var.C1;
        if (rf2Var.B1 != null) {
            rf2Var.E1 = true;
            ov1Var.w7 = true;
            if (rf2Var.E0()) {
                wallPaper = null;
            } else {
                wallPaper = rf2Var.n1.g;
            }
            TLRPC.WallPaper wallPaper2 = wallPaper;
            m04 m04Var = rf2Var.B1.a;
            boolean z2 = m04Var.a;
            mv1 mv1Var = rf2Var.n1;
            if (z2) {
                mv1Var.q(null, wallPaper2, z, Boolean.valueOf(rf2Var.C1), false);
            } else {
                mv1Var.q(m04Var, wallPaper2, z, Boolean.valueOf(rf2Var.C1), false);
            }
            ov1Var.w7 = false;
        }
    }

    @Override
    public final boolean b() {
        return this.a.C1;
    }
}

package defpackage;

import org.telegram.tgnet.TLRPC;
public final class gg2 implements ryb {
    public final mg2 a;

    public gg2(mg2 mg2Var) {
        this.a = mg2Var;
    }

    @Override
    public final boolean b() {
        return this.a.C1;
    }

    @Override
    public final boolean t() {
        return true;
    }

    @Override
    public final void y(boolean z) {
        TLRPC.WallPaper wallPaper;
        mg2 mg2Var = this.a;
        hw1 hw1Var = mg2Var.q1;
        mg2Var.C1 = !mg2Var.C1;
        if (mg2Var.B1 != null) {
            mg2Var.E1 = true;
            hw1Var.w7 = true;
            if (mg2Var.E0()) {
                wallPaper = null;
            } else {
                wallPaper = mg2Var.n1.g;
            }
            TLRPC.WallPaper wallPaper2 = wallPaper;
            p14 p14Var = mg2Var.B1.a;
            boolean z2 = p14Var.a;
            fw1 fw1Var = mg2Var.n1;
            if (z2) {
                fw1Var.r(null, wallPaper2, z, Boolean.valueOf(mg2Var.C1), false);
            } else {
                fw1Var.r(p14Var, wallPaper2, z, Boolean.valueOf(mg2Var.C1), false);
            }
            hw1Var.w7 = false;
        }
    }
}

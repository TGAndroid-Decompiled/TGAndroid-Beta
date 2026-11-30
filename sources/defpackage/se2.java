package defpackage;

import org.telegram.tgnet.TLRPC;
public final class se2 implements fub {
    public final ye2 a;

    public se2(ye2 ye2Var) {
        this.a = ye2Var;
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
        ye2 ye2Var = this.a;
        cv1 cv1Var = ye2Var.u1;
        ye2Var.G1 = !ye2Var.G1;
        if (ye2Var.F1 != null) {
            ye2Var.I1 = true;
            cv1Var.w7 = true;
            if (ye2Var.K0()) {
                wallPaper = null;
            } else {
                wallPaper = ye2Var.r1.g;
            }
            TLRPC.WallPaper wallPaper2 = wallPaper;
            qz3 qz3Var = ye2Var.F1.a;
            boolean z2 = qz3Var.a;
            av1 av1Var = ye2Var.r1;
            if (z2) {
                av1Var.q(null, wallPaper2, z, Boolean.valueOf(ye2Var.G1), false);
            } else {
                av1Var.q(qz3Var, wallPaper2, z, Boolean.valueOf(ye2Var.G1), false);
            }
            cv1Var.w7 = false;
        }
    }
}

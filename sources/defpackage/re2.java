package defpackage;

import org.telegram.tgnet.TLRPC;
public final class re2 implements xsb {
    public final xe2 a;

    public re2(xe2 xe2Var) {
        this.a = xe2Var;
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
        xe2 xe2Var = this.a;
        cv1 cv1Var = xe2Var.u1;
        xe2Var.G1 = !xe2Var.G1;
        if (xe2Var.F1 != null) {
            xe2Var.I1 = true;
            cv1Var.w7 = true;
            if (xe2Var.K0()) {
                wallPaper = null;
            } else {
                wallPaper = xe2Var.r1.g;
            }
            TLRPC.WallPaper wallPaper2 = wallPaper;
            nz3 nz3Var = xe2Var.F1.a;
            boolean z2 = nz3Var.a;
            av1 av1Var = xe2Var.r1;
            if (z2) {
                av1Var.q(null, wallPaper2, z, Boolean.valueOf(xe2Var.G1), false);
            } else {
                av1Var.q(nz3Var, wallPaper2, z, Boolean.valueOf(xe2Var.G1), false);
            }
            cv1Var.w7 = false;
        }
    }
}

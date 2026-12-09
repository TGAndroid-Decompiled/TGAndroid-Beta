package defpackage;

import org.telegram.tgnet.TLRPC;
public final class hg2 implements vyb {
    public final ng2 a;

    public hg2(ng2 ng2Var) {
        this.a = ng2Var;
    }

    @Override
    public final void C(boolean z) {
        TLRPC.WallPaper wallPaper;
        ng2 ng2Var = this.a;
        kw1 kw1Var = ng2Var.q1;
        ng2Var.C1 = !ng2Var.C1;
        if (ng2Var.B1 != null) {
            ng2Var.E1 = true;
            kw1Var.w7 = true;
            if (ng2Var.E0()) {
                wallPaper = null;
            } else {
                wallPaper = ng2Var.n1.g;
            }
            TLRPC.WallPaper wallPaper2 = wallPaper;
            r14 r14Var = ng2Var.B1.a;
            boolean z2 = r14Var.a;
            iw1 iw1Var = ng2Var.n1;
            if (z2) {
                iw1Var.r(null, wallPaper2, z, Boolean.valueOf(ng2Var.C1), false);
            } else {
                iw1Var.r(r14Var, wallPaper2, z, Boolean.valueOf(ng2Var.C1), false);
            }
            kw1Var.w7 = false;
        }
    }

    @Override
    public final boolean b() {
        return this.a.C1;
    }

    @Override
    public final boolean s() {
        return true;
    }
}

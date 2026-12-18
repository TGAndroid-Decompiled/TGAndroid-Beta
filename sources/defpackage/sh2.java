package defpackage;

import org.telegram.tgnet.TLRPC;
public final class sh2 implements x8c {
    public final yh2 a;

    public sh2(yh2 yh2Var) {
        this.a = yh2Var;
    }

    @Override
    public final boolean a() {
        return this.a.F1;
    }

    @Override
    public final boolean i() {
        return true;
    }

    @Override
    public final void m(boolean z) {
        TLRPC.WallPaper wallPaper;
        yh2 yh2Var = this.a;
        zw1 zw1Var = yh2Var.t1;
        yh2Var.F1 = !yh2Var.F1;
        if (yh2Var.E1 != null) {
            yh2Var.H1 = true;
            zw1Var.z7 = true;
            if (yh2Var.E0()) {
                wallPaper = null;
            } else {
                wallPaper = yh2Var.q1.g;
            }
            TLRPC.WallPaper wallPaper2 = wallPaper;
            a54 a54Var = yh2Var.E1.a;
            boolean z2 = a54Var.a;
            xw1 xw1Var = yh2Var.q1;
            if (z2) {
                xw1Var.r(null, wallPaper2, z, Boolean.valueOf(yh2Var.F1), false);
            } else {
                xw1Var.r(a54Var, wallPaper2, z, Boolean.valueOf(yh2Var.F1), false);
            }
            zw1Var.z7 = false;
        }
    }
}

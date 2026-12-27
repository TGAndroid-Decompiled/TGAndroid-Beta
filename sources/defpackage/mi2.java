package defpackage;

import org.telegram.tgnet.TLRPC;
public final class mi2 implements bud {
    public final ti2 a;

    public mi2(ti2 ti2Var) {
        this.a = ti2Var;
    }

    @Override
    public final void N0(boolean z) {
        TLRPC.WallPaper wallPaper;
        ti2 ti2Var = this.a;
        rx1 rx1Var = ti2Var.t1;
        ti2Var.F1 = !ti2Var.F1;
        if (ti2Var.E1 != null) {
            ti2Var.H1 = true;
            rx1Var.B7 = true;
            if (ti2Var.F0()) {
                wallPaper = null;
            } else {
                wallPaper = ti2Var.q1.g;
            }
            TLRPC.WallPaper wallPaper2 = wallPaper;
            b64 b64Var = ti2Var.E1.a;
            boolean z2 = b64Var.a;
            px1 px1Var = ti2Var.q1;
            if (z2) {
                px1Var.s(null, wallPaper2, z, Boolean.valueOf(ti2Var.F1), false);
            } else {
                px1Var.s(b64Var, wallPaper2, z, Boolean.valueOf(ti2Var.F1), false);
            }
            rx1Var.B7 = false;
        }
    }

    @Override
    public final boolean a() {
        return this.a.F1;
    }

    @Override
    public final boolean c0() {
        return true;
    }
}

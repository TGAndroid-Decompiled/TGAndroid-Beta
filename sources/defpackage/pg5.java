package defpackage;

import java.util.ArrayList;
public final class pg5 implements l0a {
    public final qg5 a;

    public pg5(qg5 qg5Var) {
        this.a = qg5Var;
    }

    @Override
    public final boolean F1(int i) {
        return true;
    }

    @Override
    public final fl6 G0() {
        return this.a.x.U1;
    }

    @Override
    public final fl6 e1() {
        return null;
    }

    @Override
    public final void o(int i) {
        qg5 qg5Var = this.a;
        rg5 rg5Var = qg5Var.x;
        if (i >= 0 && i == qg5Var.n && !qg5Var.h) {
            boolean z = true;
            int i2 = qg5Var.f - 1;
            if (rg5Var.p1.getVisibility() != 0) {
                z = false;
            }
            qg5Var.f();
            if (qg5Var.f > i2) {
                rg5Var.E0(i2);
            }
            if (!qg5Var.d.e() && rg5Var.j1.W0()) {
                rg5Var.p1.e(false, z);
            }
        }
    }

    @Override
    public final void a2(ArrayList arrayList) {
    }
}

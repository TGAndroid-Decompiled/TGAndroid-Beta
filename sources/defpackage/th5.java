package defpackage;

import java.util.ArrayList;
public final class th5 implements i2a {
    public final uh5 a;

    public th5(uh5 uh5Var) {
        this.a = uh5Var;
    }

    @Override
    public final boolean D1(int i) {
        return true;
    }

    @Override
    public final lm6 E0() {
        return this.a.x.U1;
    }

    @Override
    public final lm6 c1() {
        return null;
    }

    @Override
    public final void o(int i) {
        uh5 uh5Var = this.a;
        vh5 vh5Var = uh5Var.x;
        if (i >= 0 && i == uh5Var.n && !uh5Var.h) {
            boolean z = true;
            int i2 = uh5Var.f - 1;
            if (vh5Var.p1.getVisibility() != 0) {
                z = false;
            }
            uh5Var.f();
            if (uh5Var.f > i2) {
                vh5Var.E0(i2);
            }
            if (!uh5Var.d.e() && vh5Var.j1.W0()) {
                vh5Var.p1.e(false, z);
            }
        }
    }

    @Override
    public final void Y1(ArrayList arrayList) {
    }
}

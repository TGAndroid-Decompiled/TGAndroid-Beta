package defpackage;

import java.util.ArrayList;
public final class qg5 implements k0a {
    public final rg5 a;

    public qg5(rg5 rg5Var) {
        this.a = rg5Var;
    }

    @Override
    public final boolean F1(int i) {
        return true;
    }

    @Override
    public final gl6 G0() {
        return this.a.x.U1;
    }

    @Override
    public final gl6 e1() {
        return null;
    }

    @Override
    public final void o(int i) {
        rg5 rg5Var = this.a;
        sg5 sg5Var = rg5Var.x;
        if (i >= 0 && i == rg5Var.n && !rg5Var.h) {
            boolean z = true;
            int i2 = rg5Var.f - 1;
            if (sg5Var.p1.getVisibility() != 0) {
                z = false;
            }
            rg5Var.f();
            if (rg5Var.f > i2) {
                sg5Var.E0(i2);
            }
            if (!rg5Var.d.e() && sg5Var.j1.W0()) {
                sg5Var.p1.e(false, z);
            }
        }
    }

    @Override
    public final void a2(ArrayList arrayList) {
    }
}

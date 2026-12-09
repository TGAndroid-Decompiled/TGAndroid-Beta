package defpackage;

import java.util.ArrayList;
public final class dj5 implements o3a {
    public final ej5 a;

    public dj5(ej5 ej5Var) {
        this.a = ej5Var;
    }

    @Override
    public final boolean D1(int i) {
        return true;
    }

    @Override
    public final wn6 E0() {
        return this.a.x.U1;
    }

    @Override
    public final wn6 Z0() {
        return null;
    }

    @Override
    public final void p(int i) {
        ej5 ej5Var = this.a;
        fj5 fj5Var = ej5Var.x;
        if (i >= 0 && i == ej5Var.n && !ej5Var.h) {
            boolean z = true;
            int i2 = ej5Var.f - 1;
            if (fj5Var.p1.getVisibility() != 0) {
                z = false;
            }
            ej5Var.f();
            if (ej5Var.f > i2) {
                fj5Var.E0(i2);
            }
            if (!ej5Var.d.e() && fj5Var.j1.X0()) {
                fj5Var.p1.e(false, z);
            }
        }
    }

    @Override
    public final void Y1(ArrayList arrayList) {
    }
}

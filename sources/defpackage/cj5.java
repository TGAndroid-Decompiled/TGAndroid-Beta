package defpackage;

import java.util.ArrayList;
public final class cj5 implements f3a {
    public final dj5 a;

    public cj5(dj5 dj5Var) {
        this.a = dj5Var;
    }

    @Override
    public final boolean A1(int i) {
        return true;
    }

    @Override
    public final vn6 D0() {
        return this.a.x.U1;
    }

    @Override
    public final vn6 W0() {
        return null;
    }

    @Override
    public final void o(int i) {
        dj5 dj5Var = this.a;
        ej5 ej5Var = dj5Var.x;
        if (i >= 0 && i == dj5Var.n && !dj5Var.h) {
            boolean z = true;
            int i2 = dj5Var.f - 1;
            if (ej5Var.p1.getVisibility() != 0) {
                z = false;
            }
            dj5Var.f();
            if (dj5Var.f > i2) {
                ej5Var.E0(i2);
            }
            if (!dj5Var.d.e() && ej5Var.j1.X0()) {
                ej5Var.p1.e(false, z);
            }
        }
    }

    @Override
    public final void X1(ArrayList arrayList) {
    }
}

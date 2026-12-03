package defpackage;

import java.util.ArrayList;
public final class jh5 implements a1a {
    public final kh5 a;

    public jh5(kh5 kh5Var) {
        this.a = kh5Var;
    }

    @Override
    public final boolean C1(int i) {
        return true;
    }

    @Override
    public final zl6 D0() {
        return this.a.x.U1;
    }

    @Override
    public final zl6 a1() {
        return null;
    }

    @Override
    public final void o(int i) {
        kh5 kh5Var = this.a;
        lh5 lh5Var = kh5Var.x;
        if (i >= 0 && i == kh5Var.n && !kh5Var.h) {
            boolean z = true;
            int i2 = kh5Var.f - 1;
            if (lh5Var.p1.getVisibility() != 0) {
                z = false;
            }
            kh5Var.f();
            if (kh5Var.f > i2) {
                lh5Var.E0(i2);
            }
            if (!kh5Var.d.e() && lh5Var.j1.W0()) {
                lh5Var.p1.e(false, z);
            }
        }
    }

    @Override
    public final void X1(ArrayList arrayList) {
    }
}

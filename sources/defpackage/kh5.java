package defpackage;

import java.util.ArrayList;
public final class kh5 implements b1a {
    public final lh5 a;

    public kh5(lh5 lh5Var) {
        this.a = lh5Var;
    }

    @Override
    public final boolean C1(int i) {
        return true;
    }

    @Override
    public final am6 D0() {
        return this.a.x.U1;
    }

    @Override
    public final am6 a1() {
        return null;
    }

    @Override
    public final void o(int i) {
        lh5 lh5Var = this.a;
        mh5 mh5Var = lh5Var.x;
        if (i >= 0 && i == lh5Var.n && !lh5Var.h) {
            boolean z = true;
            int i2 = lh5Var.f - 1;
            if (mh5Var.p1.getVisibility() != 0) {
                z = false;
            }
            lh5Var.f();
            if (lh5Var.f > i2) {
                mh5Var.E0(i2);
            }
            if (!lh5Var.d.e() && mh5Var.j1.W0()) {
                mh5Var.p1.e(false, z);
            }
        }
    }

    @Override
    public final void X1(ArrayList arrayList) {
    }
}

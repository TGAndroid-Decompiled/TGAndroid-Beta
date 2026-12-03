package defpackage;

import java.util.ArrayList;
public final class lh5 implements b1a {
    public final mh5 a;

    public lh5(mh5 mh5Var) {
        this.a = mh5Var;
    }

    @Override
    public final boolean C1(int i) {
        return true;
    }

    @Override
    public final bm6 D0() {
        return this.a.x.U1;
    }

    @Override
    public final bm6 a1() {
        return null;
    }

    @Override
    public final void o(int i) {
        mh5 mh5Var = this.a;
        nh5 nh5Var = mh5Var.x;
        if (i >= 0 && i == mh5Var.n && !mh5Var.h) {
            boolean z = true;
            int i2 = mh5Var.f - 1;
            if (nh5Var.p1.getVisibility() != 0) {
                z = false;
            }
            mh5Var.f();
            if (mh5Var.f > i2) {
                nh5Var.E0(i2);
            }
            if (!mh5Var.d.e() && nh5Var.j1.W0()) {
                nh5Var.p1.e(false, z);
            }
        }
    }

    @Override
    public final void X1(ArrayList arrayList) {
    }
}

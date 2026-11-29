package defpackage;

import java.util.ArrayList;
public final class jf5 implements jy9 {
    public final kf5 a;

    public jf5(kf5 kf5Var) {
        this.a = kf5Var;
    }

    @Override
    public final boolean C1(int i) {
        return true;
    }

    @Override
    public final zj6 D0() {
        return this.a.x.Y1;
    }

    @Override
    public final zj6 a1() {
        return null;
    }

    @Override
    public final void p(int i) {
        kf5 kf5Var = this.a;
        lf5 lf5Var = kf5Var.x;
        if (i >= 0 && i == kf5Var.n && !kf5Var.h) {
            boolean z = true;
            int i2 = kf5Var.f - 1;
            if (lf5Var.t1.getVisibility() != 0) {
                z = false;
            }
            kf5Var.f();
            if (kf5Var.f > i2) {
                lf5Var.K0(i2);
            }
            if (!kf5Var.d.e() && lf5Var.n1.U0()) {
                lf5Var.t1.e(false, z);
            }
        }
    }

    @Override
    public final void X1(ArrayList arrayList) {
    }
}

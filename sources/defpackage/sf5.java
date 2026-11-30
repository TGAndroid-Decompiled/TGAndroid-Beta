package defpackage;

import java.util.ArrayList;
public final class sf5 implements iz9 {
    public final tf5 a;

    public sf5(tf5 tf5Var) {
        this.a = tf5Var;
    }

    @Override
    public final boolean C1(int i) {
        return true;
    }

    @Override
    public final ik6 D0() {
        return this.a.x.Y1;
    }

    @Override
    public final ik6 Z0() {
        return null;
    }

    @Override
    public final void p(int i) {
        tf5 tf5Var = this.a;
        uf5 uf5Var = tf5Var.x;
        if (i >= 0 && i == tf5Var.n && !tf5Var.h) {
            boolean z = true;
            int i2 = tf5Var.f - 1;
            if (uf5Var.t1.getVisibility() != 0) {
                z = false;
            }
            tf5Var.f();
            if (tf5Var.f > i2) {
                uf5Var.K0(i2);
            }
            if (!tf5Var.d.e() && uf5Var.n1.V0()) {
                uf5Var.t1.e(false, z);
            }
        }
    }

    @Override
    public final void X1(ArrayList arrayList) {
    }
}

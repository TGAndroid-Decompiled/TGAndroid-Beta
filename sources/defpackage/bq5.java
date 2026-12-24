package defpackage;

import java.util.ArrayList;
public final class bq5 implements vda {
    public final cq5 a;

    public bq5(cq5 cq5Var) {
        this.a = cq5Var;
    }

    @Override
    public final mv6 H0() {
        return null;
    }

    @Override
    public final boolean i1(int i) {
        return true;
    }

    @Override
    public final void l(int i) {
        cq5 cq5Var = this.a;
        dq5 dq5Var = cq5Var.x;
        if (i >= 0 && i == cq5Var.n && !cq5Var.h) {
            boolean z = true;
            int i2 = cq5Var.f - 1;
            if (dq5Var.s1.getVisibility() != 0) {
                z = false;
            }
            cq5Var.f();
            if (cq5Var.f > i2) {
                dq5Var.F0(i2);
            }
            if (!cq5Var.d.e() && dq5Var.m1.Z0()) {
                dq5Var.s1.e(false, z);
            }
        }
    }

    @Override
    public final mv6 u0() {
        return this.a.x.X1;
    }

    @Override
    public final void l1(ArrayList arrayList) {
    }
}

package defpackage;

import java.util.ArrayList;
public final class ck5 implements r4a {
    public final dk5 a;

    public ck5(dk5 dk5Var) {
        this.a = dk5Var;
    }

    @Override
    public final wo6 S0() {
        return this.a.x.U1;
    }

    @Override
    public final boolean T1(int i) {
        return true;
    }

    @Override
    public final void s(int i) {
        dk5 dk5Var = this.a;
        ek5 ek5Var = dk5Var.x;
        if (i >= 0 && i == dk5Var.n && !dk5Var.h) {
            boolean z = true;
            int i2 = dk5Var.f - 1;
            if (ek5Var.p1.getVisibility() != 0) {
                z = false;
            }
            dk5Var.f();
            if (dk5Var.f > i2) {
                ek5Var.E0(i2);
            }
            if (!dk5Var.d.e() && ek5Var.j1.Y0()) {
                ek5Var.p1.e(false, z);
            }
        }
    }

    @Override
    public final wo6 u1() {
        return null;
    }

    @Override
    public final void l2(ArrayList arrayList) {
    }
}

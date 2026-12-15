package defpackage;

import java.util.ArrayList;
public final class ak5 implements p4a {
    public final bk5 a;

    public ak5(bk5 bk5Var) {
        this.a = bk5Var;
    }

    @Override
    public final uo6 S0() {
        return this.a.x.U1;
    }

    @Override
    public final boolean T1(int i) {
        return true;
    }

    @Override
    public final void s(int i) {
        bk5 bk5Var = this.a;
        ck5 ck5Var = bk5Var.x;
        if (i >= 0 && i == bk5Var.n && !bk5Var.h) {
            boolean z = true;
            int i2 = bk5Var.f - 1;
            if (ck5Var.p1.getVisibility() != 0) {
                z = false;
            }
            bk5Var.f();
            if (bk5Var.f > i2) {
                ck5Var.E0(i2);
            }
            if (!bk5Var.d.e() && ck5Var.j1.Y0()) {
                ck5Var.p1.e(false, z);
            }
        }
    }

    @Override
    public final uo6 u1() {
        return null;
    }

    @Override
    public final void l2(ArrayList arrayList) {
    }
}

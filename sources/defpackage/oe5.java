package defpackage;

import java.util.ArrayList;
public final class oe5 implements by9 {
    public final pe5 a;

    public oe5(pe5 pe5Var) {
        this.a = pe5Var;
    }

    @Override
    public final boolean C1(int i) {
        return true;
    }

    @Override
    public final ej6 D0() {
        return this.a.x.Y1;
    }

    @Override
    public final ej6 Z0() {
        return null;
    }

    @Override
    public final void p(int i) {
        pe5 pe5Var = this.a;
        qe5 qe5Var = pe5Var.x;
        if (i >= 0 && i == pe5Var.n && !pe5Var.h) {
            boolean z = true;
            int i2 = pe5Var.f - 1;
            if (qe5Var.t1.getVisibility() != 0) {
                z = false;
            }
            pe5Var.f();
            if (pe5Var.f > i2) {
                qe5Var.K0(i2);
            }
            if (!pe5Var.d.e() && qe5Var.n1.V0()) {
                qe5Var.t1.e(false, z);
            }
        }
    }

    @Override
    public final void X1(ArrayList arrayList) {
    }
}

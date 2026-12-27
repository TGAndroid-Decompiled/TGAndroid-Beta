package defpackage;

import java.util.ArrayList;
public final class sp5 implements nda {
    public final tp5 a;

    public sp5(tp5 tp5Var) {
        this.a = tp5Var;
    }

    @Override
    public final fv6 F() {
        return this.a.x.X1;
    }

    @Override
    public final fv6 H() {
        return null;
    }

    @Override
    public final boolean J(int i) {
        return true;
    }

    @Override
    public final void k(int i) {
        tp5 tp5Var = this.a;
        up5 up5Var = tp5Var.x;
        if (i >= 0 && i == tp5Var.n && !tp5Var.h) {
            boolean z = true;
            int i2 = tp5Var.f - 1;
            if (up5Var.s1.getVisibility() != 0) {
                z = false;
            }
            tp5Var.f();
            if (tp5Var.f > i2) {
                up5Var.F0(i2);
            }
            if (!tp5Var.d.e() && up5Var.m1.Z0()) {
                up5Var.s1.e(false, z);
            }
        }
    }

    @Override
    public final void L(ArrayList arrayList) {
    }
}

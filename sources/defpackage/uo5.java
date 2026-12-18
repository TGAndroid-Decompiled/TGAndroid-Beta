package defpackage;

import java.util.ArrayList;
public final class uo5 implements hca {
    public final vo5 a;

    public uo5(vo5 vo5Var) {
        this.a = vo5Var;
    }

    @Override
    public final cu6 A0() {
        return this.a.x.X1;
    }

    @Override
    public final boolean B1(int i) {
        return true;
    }

    @Override
    public final cu6 c1() {
        return null;
    }

    @Override
    public final void o(int i) {
        vo5 vo5Var = this.a;
        wo5 wo5Var = vo5Var.x;
        if (i >= 0 && i == vo5Var.n && !vo5Var.h) {
            boolean z = true;
            int i2 = vo5Var.f - 1;
            if (wo5Var.s1.getVisibility() != 0) {
                z = false;
            }
            vo5Var.f();
            if (vo5Var.f > i2) {
                wo5Var.E0(i2);
            }
            if (!vo5Var.d.e() && wo5Var.m1.Y0()) {
                wo5Var.s1.e(false, z);
            }
        }
    }

    @Override
    public final void V1(ArrayList arrayList) {
    }
}

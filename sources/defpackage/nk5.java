package defpackage;

import java.util.ArrayList;
public final class nk5 implements l6a {
    public final ok5 a;

    public nk5(ok5 ok5Var) {
        this.a = ok5Var;
    }

    @Override
    public final boolean M1(int i) {
        return true;
    }

    @Override
    public final kp6 N0() {
        return this.a.x.U1;
    }

    @Override
    public final kp6 m1() {
        return null;
    }

    @Override
    public final void q(int i) {
        ok5 ok5Var = this.a;
        pk5 pk5Var = ok5Var.x;
        if (i >= 0 && i == ok5Var.n && !ok5Var.h) {
            boolean z = true;
            int i2 = ok5Var.f - 1;
            if (pk5Var.p1.getVisibility() != 0) {
                z = false;
            }
            ok5Var.f();
            if (ok5Var.f > i2) {
                pk5Var.F0(i2);
            }
            if (!ok5Var.d.e() && pk5Var.j1.Z0()) {
                pk5Var.p1.e(false, z);
            }
        }
    }

    @Override
    public final void k2(ArrayList arrayList) {
    }
}

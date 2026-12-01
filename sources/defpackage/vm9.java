package defpackage;

import java.util.ArrayList;
public final class vm9 extends erb {
    public final fn9 F0;
    public final hn9 G0;

    public vm9(hn9 hn9Var, fn9 fn9Var) {
        this.G0 = hn9Var;
        this.F0 = fn9Var;
    }

    @Override
    public final boolean B() {
        hn9 hn9Var = this.G0;
        CharSequence q = hn9Var.v3.q();
        if (q != null && q.length() != 0) {
            hn9Var.l5(q);
            return true;
        }
        return true;
    }

    @Override
    public final void C() {
        hn9 hn9Var = this.G0;
        CharSequence q = hn9Var.v3.q();
        if (q != null && q.length() > 0) {
            hn9Var.l5(q);
        }
        hn9Var.G2();
    }

    @Override
    public final void E() {
        super.E();
        this.F0.d();
    }

    @Override
    public final void G() {
        this.G0.i4();
    }

    @Override
    public final boolean I() {
        if (Z()) {
            return true;
        }
        return this.G0.b5();
    }

    @Override
    public final void J(float f, float f2) {
        hn9 hn9Var = this.G0;
        hn9Var.A3 = true;
        hn9Var.B3 = f;
        hn9Var.C3 = f2;
    }

    @Override
    public final boolean i() {
        int size;
        String str;
        int length;
        hn9 hn9Var = this.G0;
        vm9 vm9Var = hn9Var.v3;
        ArrayList arrayList = hn9Var.t3;
        boolean z = false;
        if (!arrayList.isEmpty() && vm9Var.w() && vm9Var.p0 == 0 && vm9Var.q0 == 0 && vm9Var.r0 <= 0 && vm9Var.s0 == (size = arrayList.size() - 1)) {
            xk0 xk0Var = (xk0) arrayList.get(size);
            if (dr9.n(xk0Var.b)) {
                str = fr9.l(dr9.h(xk0Var.b));
            } else {
                str = "";
            }
            int i = !str.isEmpty();
            if (vm9Var.t0 == i) {
                if (i == 1) {
                    length = str.length();
                } else {
                    length = dr9.y(xk0Var.b).length();
                }
                if (vm9Var.u0 >= length) {
                    z = true;
                }
            }
        }
        return !z;
    }

    @Override
    public final int n() {
        return this.G0.getPaddingBottom();
    }

    @Override
    public final int o() {
        return this.G0.getPaddingTop();
    }
}

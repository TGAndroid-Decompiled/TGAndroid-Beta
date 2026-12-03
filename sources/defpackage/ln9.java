package defpackage;

import java.util.ArrayList;
public final class ln9 extends zrb {
    public final vn9 F0;
    public final xn9 G0;

    public ln9(xn9 xn9Var, vn9 vn9Var) {
        this.G0 = xn9Var;
        this.F0 = vn9Var;
    }

    @Override
    public final boolean B() {
        xn9 xn9Var = this.G0;
        CharSequence q = xn9Var.v3.q();
        if (q != null && q.length() != 0) {
            xn9Var.m5(q);
            return true;
        }
        return true;
    }

    @Override
    public final void C() {
        xn9 xn9Var = this.G0;
        CharSequence q = xn9Var.v3.q();
        if (q != null && q.length() > 0) {
            xn9Var.m5(q);
        }
        xn9Var.H2();
    }

    @Override
    public final void E() {
        super.E();
        this.F0.d();
    }

    @Override
    public final void G() {
        this.G0.j4();
    }

    @Override
    public final boolean I() {
        if (Z()) {
            return true;
        }
        return this.G0.c5();
    }

    @Override
    public final void J(float f, float f2) {
        xn9 xn9Var = this.G0;
        xn9Var.A3 = true;
        xn9Var.B3 = f;
        xn9Var.C3 = f2;
    }

    @Override
    public final boolean i() {
        int size;
        String str;
        int length;
        xn9 xn9Var = this.G0;
        ln9 ln9Var = xn9Var.v3;
        ArrayList arrayList = xn9Var.t3;
        boolean z = false;
        if (!arrayList.isEmpty() && ln9Var.w() && ln9Var.p0 == 0 && ln9Var.q0 == 0 && ln9Var.r0 <= 0 && ln9Var.s0 == (size = arrayList.size() - 1)) {
            kl0 kl0Var = (kl0) arrayList.get(size);
            if (ur9.n(kl0Var.b)) {
                str = wr9.l(ur9.h(kl0Var.b));
            } else {
                str = "";
            }
            int i = !str.isEmpty();
            if (ln9Var.t0 == i) {
                if (i == 1) {
                    length = str.length();
                } else {
                    length = ur9.y(kl0Var.b).length();
                }
                if (ln9Var.u0 >= length) {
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

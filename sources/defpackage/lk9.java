package defpackage;

import java.util.ArrayList;
public final class lk9 extends qob {
    public final vk9 F0;
    public final xk9 G0;

    public lk9(xk9 xk9Var, vk9 vk9Var) {
        this.G0 = xk9Var;
        this.F0 = vk9Var;
    }

    @Override
    public final boolean B() {
        xk9 xk9Var = this.G0;
        CharSequence q = xk9Var.v3.q();
        if (q != null && q.length() != 0) {
            xk9Var.i5(q);
            return true;
        }
        return true;
    }

    @Override
    public final void C() {
        xk9 xk9Var = this.G0;
        CharSequence q = xk9Var.v3.q();
        if (q != null && q.length() > 0) {
            xk9Var.i5(q);
        }
        xk9Var.D2();
    }

    @Override
    public final void E() {
        super.E();
        this.F0.f();
    }

    @Override
    public final void G() {
        this.G0.f4();
    }

    @Override
    public final boolean I() {
        if (Z()) {
            return true;
        }
        return this.G0.Y4();
    }

    @Override
    public final void J(float f, float f2) {
        xk9 xk9Var = this.G0;
        xk9Var.A3 = true;
        xk9Var.B3 = f;
        xk9Var.C3 = f2;
    }

    @Override
    public final boolean i() {
        int size;
        String str;
        int length;
        xk9 xk9Var = this.G0;
        lk9 lk9Var = xk9Var.v3;
        ArrayList arrayList = xk9Var.t3;
        boolean z = false;
        if (!arrayList.isEmpty() && lk9Var.w() && lk9Var.p0 == 0 && lk9Var.q0 == 0 && lk9Var.r0 <= 0 && lk9Var.s0 == (size = arrayList.size() - 1)) {
            mk0 mk0Var = (mk0) arrayList.get(size);
            if (so9.n(mk0Var.b)) {
                str = uo9.l(so9.h(mk0Var.b));
            } else {
                str = "";
            }
            int i = !str.isEmpty();
            if (lk9Var.t0 == i) {
                if (i == 1) {
                    length = str.length();
                } else {
                    length = so9.y(mk0Var.b).length();
                }
                if (lk9Var.u0 >= length) {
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

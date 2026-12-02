package defpackage;

import java.util.ArrayList;
public final class mn9 extends zrb {
    public final wn9 F0;
    public final yn9 G0;

    public mn9(yn9 yn9Var, wn9 wn9Var) {
        this.G0 = yn9Var;
        this.F0 = wn9Var;
    }

    @Override
    public final boolean B() {
        yn9 yn9Var = this.G0;
        CharSequence q = yn9Var.v3.q();
        if (q != null && q.length() != 0) {
            yn9Var.m5(q);
            return true;
        }
        return true;
    }

    @Override
    public final void C() {
        yn9 yn9Var = this.G0;
        CharSequence q = yn9Var.v3.q();
        if (q != null && q.length() > 0) {
            yn9Var.m5(q);
        }
        yn9Var.H2();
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
        yn9 yn9Var = this.G0;
        yn9Var.A3 = true;
        yn9Var.B3 = f;
        yn9Var.C3 = f2;
    }

    @Override
    public final boolean i() {
        int size;
        String str;
        int length;
        yn9 yn9Var = this.G0;
        mn9 mn9Var = yn9Var.v3;
        ArrayList arrayList = yn9Var.t3;
        boolean z = false;
        if (!arrayList.isEmpty() && mn9Var.w() && mn9Var.p0 == 0 && mn9Var.q0 == 0 && mn9Var.r0 <= 0 && mn9Var.s0 == (size = arrayList.size() - 1)) {
            jl0 jl0Var = (jl0) arrayList.get(size);
            if (ur9.n(jl0Var.b)) {
                str = wr9.l(ur9.h(jl0Var.b));
            } else {
                str = "";
            }
            int i = !str.isEmpty();
            if (mn9Var.t0 == i) {
                if (i == 1) {
                    length = str.length();
                } else {
                    length = ur9.y(jl0Var.b).length();
                }
                if (mn9Var.u0 >= length) {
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

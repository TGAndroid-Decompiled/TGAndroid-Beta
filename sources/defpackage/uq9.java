package defpackage;

import java.util.ArrayList;
public final class uq9 extends yvb {
    public final er9 F0;
    public final gr9 G0;

    public uq9(gr9 gr9Var, er9 er9Var) {
        this.G0 = gr9Var;
        this.F0 = er9Var;
    }

    @Override
    public final boolean B() {
        gr9 gr9Var = this.G0;
        CharSequence q = gr9Var.w3.q();
        if (q != null && q.length() != 0) {
            gr9Var.m5(q);
            return true;
        }
        return true;
    }

    @Override
    public final void C() {
        gr9 gr9Var = this.G0;
        CharSequence q = gr9Var.w3.q();
        if (q != null && q.length() > 0) {
            gr9Var.m5(q);
        }
        gr9Var.H2();
    }

    @Override
    public final void E() {
        super.E();
        this.F0.n();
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
        gr9 gr9Var = this.G0;
        gr9Var.B3 = true;
        gr9Var.C3 = f;
        gr9Var.D3 = f2;
    }

    @Override
    public final boolean i() {
        int size;
        String str;
        int length;
        gr9 gr9Var = this.G0;
        uq9 uq9Var = gr9Var.w3;
        ArrayList arrayList = gr9Var.u3;
        boolean z = false;
        if (!arrayList.isEmpty() && uq9Var.w() && uq9Var.p0 == 0 && uq9Var.q0 == 0 && uq9Var.r0 <= 0 && uq9Var.s0 == (size = arrayList.size() - 1)) {
            wl0 wl0Var = (wl0) arrayList.get(size);
            if (cv9.n(wl0Var.b)) {
                str = ev9.l(cv9.h(wl0Var.b));
            } else {
                str = "";
            }
            int i = !str.isEmpty();
            if (uq9Var.t0 == i) {
                if (i == 1) {
                    length = str.length();
                } else {
                    length = cv9.y(wl0Var.b).length();
                }
                if (uq9Var.u0 >= length) {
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

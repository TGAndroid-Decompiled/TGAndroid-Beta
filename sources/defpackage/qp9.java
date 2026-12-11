package defpackage;

import java.util.ArrayList;
public final class qp9 extends lub {
    public final aq9 F0;
    public final cq9 G0;

    public qp9(cq9 cq9Var, aq9 aq9Var) {
        this.G0 = cq9Var;
        this.F0 = aq9Var;
    }

    @Override
    public final boolean B() {
        cq9 cq9Var = this.G0;
        CharSequence q = cq9Var.w3.q();
        if (q != null && q.length() != 0) {
            cq9Var.m5(q);
            return true;
        }
        return true;
    }

    @Override
    public final void C() {
        cq9 cq9Var = this.G0;
        CharSequence q = cq9Var.w3.q();
        if (q != null && q.length() > 0) {
            cq9Var.m5(q);
        }
        cq9Var.H2();
    }

    @Override
    public final void E() {
        super.E();
        this.F0.f();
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
        cq9 cq9Var = this.G0;
        cq9Var.B3 = true;
        cq9Var.C3 = f;
        cq9Var.D3 = f2;
    }

    @Override
    public final boolean i() {
        int size;
        String str;
        int length;
        cq9 cq9Var = this.G0;
        qp9 qp9Var = cq9Var.w3;
        ArrayList arrayList = cq9Var.u3;
        boolean z = false;
        if (!arrayList.isEmpty() && qp9Var.w() && qp9Var.p0 == 0 && qp9Var.q0 == 0 && qp9Var.r0 <= 0 && qp9Var.s0 == (size = arrayList.size() - 1)) {
            wl0 wl0Var = (wl0) arrayList.get(size);
            if (xt9.n(wl0Var.b)) {
                str = zt9.l(xt9.h(wl0Var.b));
            } else {
                str = "";
            }
            int i = !str.isEmpty();
            if (qp9Var.t0 == i) {
                if (i == 1) {
                    length = str.length();
                } else {
                    length = xt9.y(wl0Var.b).length();
                }
                if (qp9Var.u0 >= length) {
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

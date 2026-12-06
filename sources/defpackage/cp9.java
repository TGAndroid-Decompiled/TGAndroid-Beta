package defpackage;

import java.util.ArrayList;
public final class cp9 extends ttb {
    public final mp9 F0;
    public final op9 G0;

    public cp9(op9 op9Var, mp9 mp9Var) {
        this.G0 = op9Var;
        this.F0 = mp9Var;
    }

    @Override
    public final boolean B() {
        op9 op9Var = this.G0;
        CharSequence q = op9Var.w3.q();
        if (q != null && q.length() != 0) {
            op9Var.m5(q);
            return true;
        }
        return true;
    }

    @Override
    public final void C() {
        op9 op9Var = this.G0;
        CharSequence q = op9Var.w3.q();
        if (q != null && q.length() > 0) {
            op9Var.m5(q);
        }
        op9Var.H2();
    }

    @Override
    public final void E() {
        super.E();
        this.F0.e();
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
        op9 op9Var = this.G0;
        op9Var.B3 = true;
        op9Var.C3 = f;
        op9Var.D3 = f2;
    }

    @Override
    public final boolean i() {
        int size;
        String str;
        int length;
        op9 op9Var = this.G0;
        cp9 cp9Var = op9Var.w3;
        ArrayList arrayList = op9Var.u3;
        boolean z = false;
        if (!arrayList.isEmpty() && cp9Var.w() && cp9Var.p0 == 0 && cp9Var.q0 == 0 && cp9Var.r0 <= 0 && cp9Var.s0 == (size = arrayList.size() - 1)) {
            ql0 ql0Var = (ql0) arrayList.get(size);
            if (kt9.n(ql0Var.b)) {
                str = mt9.l(kt9.h(ql0Var.b));
            } else {
                str = "";
            }
            int i = !str.isEmpty();
            if (cp9Var.t0 == i) {
                if (i == 1) {
                    length = str.length();
                } else {
                    length = kt9.y(ql0Var.b).length();
                }
                if (cp9Var.u0 >= length) {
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

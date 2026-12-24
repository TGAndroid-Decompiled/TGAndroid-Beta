package defpackage;

import java.util.ArrayList;
public final class vs9 extends qyb {
    public final ft9 F0;
    public final ht9 G0;

    public vs9(ht9 ht9Var, ft9 ft9Var) {
        this.G0 = ht9Var;
        this.F0 = ft9Var;
    }

    @Override
    public final boolean B() {
        ht9 ht9Var = this.G0;
        CharSequence q = ht9Var.v3.q();
        if (q != null && q.length() != 0) {
            ht9Var.n5(q);
            return true;
        }
        return true;
    }

    @Override
    public final void C() {
        ht9 ht9Var = this.G0;
        CharSequence q = ht9Var.v3.q();
        if (q != null && q.length() > 0) {
            ht9Var.n5(q);
        }
        ht9Var.I2();
    }

    @Override
    public final void E() {
        super.E();
        this.F0.r();
    }

    @Override
    public final void G() {
        this.G0.k4();
    }

    @Override
    public final boolean I() {
        if (Z()) {
            return true;
        }
        return this.G0.d5();
    }

    @Override
    public final void J(float f, float f2) {
        ht9 ht9Var = this.G0;
        ht9Var.A3 = true;
        ht9Var.B3 = f;
        ht9Var.C3 = f2;
    }

    @Override
    public final boolean i() {
        int size;
        String str;
        int length;
        ht9 ht9Var = this.G0;
        vs9 vs9Var = ht9Var.v3;
        ArrayList arrayList = ht9Var.t3;
        boolean z = false;
        if (!arrayList.isEmpty() && vs9Var.w() && vs9Var.p0 == 0 && vs9Var.q0 == 0 && vs9Var.r0 <= 0 && vs9Var.s0 == (size = arrayList.size() - 1)) {
            vl0 vl0Var = (vl0) arrayList.get(size);
            if (dx9.n(vl0Var.b)) {
                str = fx9.l(dx9.h(vl0Var.b));
            } else {
                str = "";
            }
            int i = !str.isEmpty();
            if (vs9Var.t0 == i) {
                if (i == 1) {
                    length = str.length();
                } else {
                    length = dx9.y(vl0Var.b).length();
                }
                if (vs9Var.u0 >= length) {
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

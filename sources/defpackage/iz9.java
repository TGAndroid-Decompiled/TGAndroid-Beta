package defpackage;

import java.util.ArrayList;
public final class iz9 extends qpd {
    public final sz9 F0;
    public final uz9 G0;

    public iz9(uz9 uz9Var, sz9 sz9Var) {
        this.G0 = uz9Var;
        this.F0 = sz9Var;
    }

    @Override
    public final boolean B() {
        uz9 uz9Var = this.G0;
        CharSequence q = uz9Var.y3.q();
        if (q != null && q.length() != 0) {
            uz9Var.o5(q);
            return true;
        }
        return true;
    }

    @Override
    public final void C() {
        uz9 uz9Var = this.G0;
        CharSequence q = uz9Var.y3.q();
        if (q != null && q.length() > 0) {
            uz9Var.o5(q);
        }
        uz9Var.J2();
    }

    @Override
    public final void E() {
        super.E();
        this.F0.O();
    }

    @Override
    public final void G() {
        this.G0.l4();
    }

    @Override
    public final boolean I() {
        if (Z()) {
            return true;
        }
        return this.G0.e5();
    }

    @Override
    public final void J(float f, float f2) {
        uz9 uz9Var = this.G0;
        uz9Var.D3 = true;
        uz9Var.E3 = f;
        uz9Var.F3 = f2;
    }

    @Override
    public final boolean i() {
        int size;
        String str;
        int length;
        uz9 uz9Var = this.G0;
        iz9 iz9Var = uz9Var.y3;
        ArrayList arrayList = uz9Var.w3;
        boolean z = false;
        if (!arrayList.isEmpty() && iz9Var.w() && iz9Var.p0 == 0 && iz9Var.q0 == 0 && iz9Var.r0 <= 0 && iz9Var.s0 == (size = arrayList.size() - 1)) {
            jn0 jn0Var = (jn0) arrayList.get(size);
            if (p3a.n(jn0Var.b)) {
                str = r3a.l(p3a.i(jn0Var.b));
            } else {
                str = "";
            }
            int i = !str.isEmpty();
            if (iz9Var.t0 == i) {
                if (i == 1) {
                    length = str.length();
                } else {
                    length = p3a.y(jn0Var.b).length();
                }
                if (iz9Var.u0 >= length) {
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

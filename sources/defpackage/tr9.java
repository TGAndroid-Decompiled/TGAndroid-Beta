package defpackage;

import java.util.ArrayList;
public final class tr9 extends yje {
    public final ds9 F0;
    public final fs9 G0;

    public tr9(fs9 fs9Var, ds9 ds9Var) {
        this.G0 = fs9Var;
        this.F0 = ds9Var;
    }

    @Override
    public final boolean B() {
        fs9 fs9Var = this.G0;
        CharSequence q = fs9Var.y3.q();
        if (q != null && q.length() != 0) {
            fs9Var.o5(q);
            return true;
        }
        return true;
    }

    @Override
    public final void C() {
        fs9 fs9Var = this.G0;
        CharSequence q = fs9Var.y3.q();
        if (q != null && q.length() > 0) {
            fs9Var.o5(q);
        }
        fs9Var.J2();
    }

    @Override
    public final void E() {
        super.E();
        this.F0.w();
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
        fs9 fs9Var = this.G0;
        fs9Var.D3 = true;
        fs9Var.E3 = f;
        fs9Var.F3 = f2;
    }

    @Override
    public final boolean i() {
        int size;
        String str;
        int length;
        fs9 fs9Var = this.G0;
        tr9 tr9Var = fs9Var.y3;
        ArrayList arrayList = fs9Var.w3;
        boolean z = false;
        if (!arrayList.isEmpty() && tr9Var.w() && tr9Var.p0 == 0 && tr9Var.q0 == 0 && tr9Var.r0 <= 0 && tr9Var.s0 == (size = arrayList.size() - 1)) {
            nm0 nm0Var = (nm0) arrayList.get(size);
            if (bw9.n(nm0Var.b)) {
                str = dw9.l(bw9.i(nm0Var.b));
            } else {
                str = "";
            }
            int i = !str.isEmpty();
            if (tr9Var.t0 == i) {
                if (i == 1) {
                    length = str.length();
                } else {
                    length = bw9.y(nm0Var.b).length();
                }
                if (tr9Var.u0 >= length) {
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

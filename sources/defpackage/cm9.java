package defpackage;

import java.util.ArrayList;
public final class cm9 extends ate {
    public final mm9 F0;
    public final om9 G0;

    public cm9(om9 om9Var, mm9 mm9Var) {
        this.G0 = om9Var;
        this.F0 = mm9Var;
    }

    @Override
    public final boolean B() {
        om9 om9Var = this.G0;
        CharSequence q = om9Var.y3.q();
        if (q != null && q.length() != 0) {
            om9Var.o5(q);
            return true;
        }
        return true;
    }

    @Override
    public final void C() {
        om9 om9Var = this.G0;
        CharSequence q = om9Var.y3.q();
        if (q != null && q.length() > 0) {
            om9Var.o5(q);
        }
        om9Var.J2();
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
        om9 om9Var = this.G0;
        om9Var.D3 = true;
        om9Var.E3 = f;
        om9Var.F3 = f2;
    }

    @Override
    public final boolean i() {
        int size;
        String str;
        int length;
        om9 om9Var = this.G0;
        cm9 cm9Var = om9Var.y3;
        ArrayList arrayList = om9Var.w3;
        boolean z = false;
        if (!arrayList.isEmpty() && cm9Var.w() && cm9Var.p0 == 0 && cm9Var.q0 == 0 && cm9Var.r0 <= 0 && cm9Var.s0 == (size = arrayList.size() - 1)) {
            hm0 hm0Var = (hm0) arrayList.get(size);
            if (cq9.n(hm0Var.b)) {
                str = eq9.l(cq9.i(hm0Var.b));
            } else {
                str = "";
            }
            int i = !str.isEmpty();
            if (cm9Var.t0 == i) {
                if (i == 1) {
                    length = str.length();
                } else {
                    length = cq9.y(hm0Var.b).length();
                }
                if (cm9Var.u0 >= length) {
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

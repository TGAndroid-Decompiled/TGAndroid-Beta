package defpackage;

import java.util.ArrayList;
public final class ny9 extends f5c {
    public final yy9 F0;
    public final az9 G0;

    public ny9(az9 az9Var, yy9 yy9Var) {
        this.G0 = az9Var;
        this.F0 = yy9Var;
    }

    @Override
    public final boolean B() {
        az9 az9Var = this.G0;
        CharSequence q = az9Var.y3.q();
        if (q != null && q.length() != 0) {
            az9Var.o5(q);
            return true;
        }
        return true;
    }

    @Override
    public final void C() {
        az9 az9Var = this.G0;
        CharSequence q = az9Var.y3.q();
        if (q != null && q.length() > 0) {
            az9Var.o5(q);
        }
        az9Var.J2();
    }

    @Override
    public final void E() {
        super.E();
        this.F0.y();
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
        az9 az9Var = this.G0;
        az9Var.D3 = true;
        az9Var.E3 = f;
        az9Var.F3 = f2;
    }

    @Override
    public final boolean i() {
        int size;
        String str;
        int length;
        az9 az9Var = this.G0;
        ny9 ny9Var = az9Var.y3;
        ArrayList arrayList = az9Var.w3;
        boolean z = false;
        if (!arrayList.isEmpty() && ny9Var.w() && ny9Var.p0 == 0 && ny9Var.q0 == 0 && ny9Var.r0 <= 0 && ny9Var.s0 == (size = arrayList.size() - 1)) {
            mn0 mn0Var = (mn0) arrayList.get(size);
            if (v2a.n(mn0Var.b)) {
                str = x2a.l(v2a.i(mn0Var.b));
            } else {
                str = "";
            }
            int i = !str.isEmpty();
            if (ny9Var.t0 == i) {
                if (i == 1) {
                    length = str.length();
                } else {
                    length = v2a.y(mn0Var.b).length();
                }
                if (ny9Var.u0 >= length) {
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

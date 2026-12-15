package defpackage;

import java.util.ArrayList;
public final class ar9 extends jwb {
    public final kr9 F0;
    public final mr9 G0;

    public ar9(mr9 mr9Var, kr9 kr9Var) {
        this.G0 = mr9Var;
        this.F0 = kr9Var;
    }

    @Override
    public final boolean B() {
        mr9 mr9Var = this.G0;
        CharSequence q = mr9Var.w3.q();
        if (q != null && q.length() != 0) {
            mr9Var.m5(q);
            return true;
        }
        return true;
    }

    @Override
    public final void C() {
        mr9 mr9Var = this.G0;
        CharSequence q = mr9Var.w3.q();
        if (q != null && q.length() > 0) {
            mr9Var.m5(q);
        }
        mr9Var.H2();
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
        mr9 mr9Var = this.G0;
        mr9Var.B3 = true;
        mr9Var.C3 = f;
        mr9Var.D3 = f2;
    }

    @Override
    public final boolean i() {
        int size;
        String str;
        int length;
        mr9 mr9Var = this.G0;
        ar9 ar9Var = mr9Var.w3;
        ArrayList arrayList = mr9Var.u3;
        boolean z = false;
        if (!arrayList.isEmpty() && ar9Var.w() && ar9Var.p0 == 0 && ar9Var.q0 == 0 && ar9Var.r0 <= 0 && ar9Var.s0 == (size = arrayList.size() - 1)) {
            wl0 wl0Var = (wl0) arrayList.get(size);
            if (jv9.n(wl0Var.b)) {
                str = lv9.l(jv9.h(wl0Var.b));
            } else {
                str = "";
            }
            int i = !str.isEmpty();
            if (ar9Var.t0 == i) {
                if (i == 1) {
                    length = str.length();
                } else {
                    length = jv9.y(wl0Var.b).length();
                }
                if (ar9Var.u0 >= length) {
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

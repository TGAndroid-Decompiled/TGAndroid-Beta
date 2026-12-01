package defpackage;

import java.util.ArrayList;
public final class sm9 extends brb {
    public final cn9 F0;
    public final en9 G0;

    public sm9(en9 en9Var, cn9 cn9Var) {
        this.G0 = en9Var;
        this.F0 = cn9Var;
    }

    @Override
    public final boolean B() {
        en9 en9Var = this.G0;
        CharSequence q = en9Var.v3.q();
        if (q != null && q.length() != 0) {
            en9Var.l5(q);
            return true;
        }
        return true;
    }

    @Override
    public final void C() {
        en9 en9Var = this.G0;
        CharSequence q = en9Var.v3.q();
        if (q != null && q.length() > 0) {
            en9Var.l5(q);
        }
        en9Var.G2();
    }

    @Override
    public final void E() {
        super.E();
        this.F0.d();
    }

    @Override
    public final void G() {
        this.G0.i4();
    }

    @Override
    public final boolean I() {
        if (Z()) {
            return true;
        }
        return this.G0.b5();
    }

    @Override
    public final void J(float f, float f2) {
        en9 en9Var = this.G0;
        en9Var.A3 = true;
        en9Var.B3 = f;
        en9Var.C3 = f2;
    }

    @Override
    public final boolean i() {
        int size;
        String str;
        int length;
        en9 en9Var = this.G0;
        sm9 sm9Var = en9Var.v3;
        ArrayList arrayList = en9Var.t3;
        boolean z = false;
        if (!arrayList.isEmpty() && sm9Var.w() && sm9Var.p0 == 0 && sm9Var.q0 == 0 && sm9Var.r0 <= 0 && sm9Var.s0 == (size = arrayList.size() - 1)) {
            xk0 xk0Var = (xk0) arrayList.get(size);
            if (ar9.n(xk0Var.b)) {
                str = cr9.l(ar9.h(xk0Var.b));
            } else {
                str = "";
            }
            int i = !str.isEmpty();
            if (sm9Var.t0 == i) {
                if (i == 1) {
                    length = str.length();
                } else {
                    length = ar9.y(xk0Var.b).length();
                }
                if (sm9Var.u0 >= length) {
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

package defpackage;

import java.util.ArrayList;
public final class ro9 extends mtb {
    public final bp9 F0;
    public final dp9 G0;

    public ro9(dp9 dp9Var, bp9 bp9Var) {
        this.G0 = dp9Var;
        this.F0 = bp9Var;
    }

    @Override
    public final boolean B() {
        dp9 dp9Var = this.G0;
        CharSequence q = dp9Var.v3.q();
        if (q != null && q.length() != 0) {
            dp9Var.l5(q);
            return true;
        }
        return true;
    }

    @Override
    public final void C() {
        dp9 dp9Var = this.G0;
        CharSequence q = dp9Var.v3.q();
        if (q != null && q.length() > 0) {
            dp9Var.l5(q);
        }
        dp9Var.G2();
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
        dp9 dp9Var = this.G0;
        dp9Var.A3 = true;
        dp9Var.B3 = f;
        dp9Var.C3 = f2;
    }

    @Override
    public final boolean i() {
        int size;
        String str;
        int length;
        dp9 dp9Var = this.G0;
        ro9 ro9Var = dp9Var.v3;
        ArrayList arrayList = dp9Var.t3;
        boolean z = false;
        if (!arrayList.isEmpty() && ro9Var.w() && ro9Var.p0 == 0 && ro9Var.q0 == 0 && ro9Var.r0 <= 0 && ro9Var.s0 == (size = arrayList.size() - 1)) {
            kl0 kl0Var = (kl0) arrayList.get(size);
            if (zs9.n(kl0Var.b)) {
                str = bt9.l(zs9.h(kl0Var.b));
            } else {
                str = "";
            }
            int i = !str.isEmpty();
            if (ro9Var.t0 == i) {
                if (i == 1) {
                    length = str.length();
                } else {
                    length = zs9.y(kl0Var.b).length();
                }
                if (ro9Var.u0 >= length) {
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

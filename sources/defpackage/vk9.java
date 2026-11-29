package defpackage;

import java.util.ArrayList;
public final class vk9 extends cpb {
    public final fl9 F0;
    public final hl9 G0;

    public vk9(hl9 hl9Var, fl9 fl9Var) {
        this.G0 = hl9Var;
        this.F0 = fl9Var;
    }

    @Override
    public final boolean B() {
        hl9 hl9Var = this.G0;
        CharSequence q = hl9Var.v3.q();
        if (q != null && q.length() != 0) {
            hl9Var.h5(q);
            return true;
        }
        return true;
    }

    @Override
    public final void C() {
        hl9 hl9Var = this.G0;
        CharSequence q = hl9Var.v3.q();
        if (q != null && q.length() > 0) {
            hl9Var.h5(q);
        }
        hl9Var.C2();
    }

    @Override
    public final void E() {
        super.E();
        this.F0.f();
    }

    @Override
    public final void G() {
        this.G0.e4();
    }

    @Override
    public final boolean I() {
        if (Z()) {
            return true;
        }
        return this.G0.X4();
    }

    @Override
    public final void J(float f, float f2) {
        hl9 hl9Var = this.G0;
        hl9Var.A3 = true;
        hl9Var.B3 = f;
        hl9Var.C3 = f2;
    }

    @Override
    public final boolean i() {
        int size;
        String str;
        int length;
        hl9 hl9Var = this.G0;
        vk9 vk9Var = hl9Var.v3;
        ArrayList arrayList = hl9Var.t3;
        boolean z = false;
        if (!arrayList.isEmpty() && vk9Var.w() && vk9Var.p0 == 0 && vk9Var.q0 == 0 && vk9Var.r0 <= 0 && vk9Var.s0 == (size = arrayList.size() - 1)) {
            ml0 ml0Var = (ml0) arrayList.get(size);
            if (cp9.n(ml0Var.b)) {
                str = ep9.l(cp9.h(ml0Var.b));
            } else {
                str = "";
            }
            int i = !str.isEmpty();
            if (vk9Var.t0 == i) {
                if (i == 1) {
                    length = str.length();
                } else {
                    length = cp9.y(ml0Var.b).length();
                }
                if (vk9Var.u0 >= length) {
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

package defpackage;

import java.util.ArrayList;
public final class aq9 extends che {
    public final kq9 F0;
    public final mq9 G0;

    public aq9(mq9 mq9Var, kq9 kq9Var) {
        this.G0 = mq9Var;
        this.F0 = kq9Var;
    }

    @Override
    public final boolean B() {
        mq9 mq9Var = this.G0;
        CharSequence q = mq9Var.y3.q();
        if (q != null && q.length() != 0) {
            mq9Var.o5(q);
            return true;
        }
        return true;
    }

    @Override
    public final void C() {
        mq9 mq9Var = this.G0;
        CharSequence q = mq9Var.y3.q();
        if (q != null && q.length() > 0) {
            mq9Var.o5(q);
        }
        mq9Var.J2();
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
        mq9 mq9Var = this.G0;
        mq9Var.D3 = true;
        mq9Var.E3 = f;
        mq9Var.F3 = f2;
    }

    @Override
    public final boolean i() {
        int size;
        String str;
        int length;
        mq9 mq9Var = this.G0;
        aq9 aq9Var = mq9Var.y3;
        ArrayList arrayList = mq9Var.w3;
        boolean z = false;
        if (!arrayList.isEmpty() && aq9Var.w() && aq9Var.p0 == 0 && aq9Var.q0 == 0 && aq9Var.r0 <= 0 && aq9Var.s0 == (size = arrayList.size() - 1)) {
            nm0 nm0Var = (nm0) arrayList.get(size);
            if (hu9.n(nm0Var.b)) {
                str = ju9.l(hu9.i(nm0Var.b));
            } else {
                str = "";
            }
            int i = !str.isEmpty();
            if (aq9Var.t0 == i) {
                if (i == 1) {
                    length = str.length();
                } else {
                    length = hu9.y(nm0Var.b).length();
                }
                if (aq9Var.u0 >= length) {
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

package defpackage;

import java.util.ArrayList;
public final class sl9 extends ypb {
    public final cm9 F0;
    public final em9 G0;

    public sl9(em9 em9Var, cm9 cm9Var) {
        this.G0 = em9Var;
        this.F0 = cm9Var;
    }

    @Override
    public final boolean B() {
        em9 em9Var = this.G0;
        CharSequence q = em9Var.v3.q();
        if (q != null && q.length() != 0) {
            em9Var.i5(q);
            return true;
        }
        return true;
    }

    @Override
    public final void C() {
        em9 em9Var = this.G0;
        CharSequence q = em9Var.v3.q();
        if (q != null && q.length() > 0) {
            em9Var.i5(q);
        }
        em9Var.D2();
    }

    @Override
    public final void E() {
        super.E();
        this.F0.i();
    }

    @Override
    public final void G() {
        this.G0.f4();
    }

    @Override
    public final boolean I() {
        if (Z()) {
            return true;
        }
        return this.G0.Y4();
    }

    @Override
    public final void J(float f, float f2) {
        em9 em9Var = this.G0;
        em9Var.A3 = true;
        em9Var.B3 = f;
        em9Var.C3 = f2;
    }

    @Override
    public final boolean i() {
        int size;
        String str;
        int length;
        em9 em9Var = this.G0;
        sl9 sl9Var = em9Var.v3;
        ArrayList arrayList = em9Var.t3;
        boolean z = false;
        if (!arrayList.isEmpty() && sl9Var.w() && sl9Var.p0 == 0 && sl9Var.q0 == 0 && sl9Var.r0 <= 0 && sl9Var.s0 == (size = arrayList.size() - 1)) {
            mk0 mk0Var = (mk0) arrayList.get(size);
            if (aq9.n(mk0Var.b)) {
                str = cq9.l(aq9.h(mk0Var.b));
            } else {
                str = "";
            }
            int i = !str.isEmpty();
            if (sl9Var.t0 == i) {
                if (i == 1) {
                    length = str.length();
                } else {
                    length = aq9.y(mk0Var.b).length();
                }
                if (sl9Var.u0 >= length) {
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

package defpackage;

import java.util.ArrayList;
public final class pz9 extends m6c {
    public final zz9 F0;
    public final b0a G0;

    public pz9(b0a b0aVar, zz9 zz9Var) {
        this.G0 = b0aVar;
        this.F0 = zz9Var;
    }

    @Override
    public final boolean B() {
        b0a b0aVar = this.G0;
        CharSequence q = b0aVar.y3.q();
        if (q != null && q.length() != 0) {
            b0aVar.n5(q);
            return true;
        }
        return true;
    }

    @Override
    public final void C() {
        b0a b0aVar = this.G0;
        CharSequence q = b0aVar.y3.q();
        if (q != null && q.length() > 0) {
            b0aVar.n5(q);
        }
        b0aVar.I2();
    }

    @Override
    public final void E() {
        super.E();
        this.F0.y();
    }

    @Override
    public final void G() {
        this.G0.k4();
    }

    @Override
    public final boolean I() {
        if (Z()) {
            return true;
        }
        return this.G0.d5();
    }

    @Override
    public final void J(float f, float f2) {
        b0a b0aVar = this.G0;
        b0aVar.D3 = true;
        b0aVar.E3 = f;
        b0aVar.F3 = f2;
    }

    @Override
    public final boolean i() {
        int size;
        String str;
        int length;
        b0a b0aVar = this.G0;
        pz9 pz9Var = b0aVar.y3;
        ArrayList arrayList = b0aVar.w3;
        boolean z = false;
        if (!arrayList.isEmpty() && pz9Var.w() && pz9Var.p0 == 0 && pz9Var.q0 == 0 && pz9Var.r0 <= 0 && pz9Var.s0 == (size = arrayList.size() - 1)) {
            nn0 nn0Var = (nn0) arrayList.get(size);
            if (w3a.n(nn0Var.b)) {
                str = y3a.l(w3a.i(nn0Var.b));
            } else {
                str = "";
            }
            int i = !str.isEmpty();
            if (pz9Var.t0 == i) {
                if (i == 1) {
                    length = str.length();
                } else {
                    length = w3a.y(nn0Var.b).length();
                }
                if (pz9Var.u0 >= length) {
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

package defpackage;
public final class di2 implements jv9 {
    public final ei2 a;
    public final hv9 b;
    public final int c;
    public boolean d;
    public final ei2 e;

    public di2(ei2 ei2Var, ei2 ei2Var2, hv9 hv9Var, int i) {
        this.e = ei2Var;
        this.a = ei2Var2;
        this.b = hv9Var;
        this.c = i;
    }

    @Override
    public final int a() {
        return 0;
    }

    public final void b() {
        if (!this.d) {
            ei2 ei2Var = this.e;
            kp kpVar = ei2Var.h;
            int[] iArr = ei2Var.b;
            int i = this.c;
            kpVar.i(iArr[i], ei2Var.c[i], 0, null, ei2Var.K);
            this.d = true;
        }
    }

    @Override
    public final int i(vn4 vn4Var, ba3 ba3Var, int i) {
        ei2 ei2Var = this.e;
        if (!ei2Var.y()) {
            pg0 pg0Var = ei2Var.M;
            hv9 hv9Var = this.b;
            if (pg0Var != null && pg0Var.e(this.c + 1) <= hv9Var.v()) {
                return -3;
            }
            b();
            return hv9Var.F(vn4Var, ba3Var, i, ei2Var.S);
        }
        return -3;
    }

    @Override
    public final boolean k() {
        ei2 ei2Var = this.e;
        if (!ei2Var.y() && this.b.A(ei2Var.S)) {
            return true;
        }
        return false;
    }

    @Override
    public final int o(long j) {
        ei2 ei2Var = this.e;
        if (ei2Var.y()) {
            return 0;
        }
        boolean z = ei2Var.S;
        hv9 hv9Var = this.b;
        int x = hv9Var.x(j, z);
        pg0 pg0Var = ei2Var.M;
        if (pg0Var != null) {
            x = Math.min(x, pg0Var.e(this.c + 1) - hv9Var.v());
        }
        hv9Var.L(x);
        if (x > 0) {
            b();
        }
        return x;
    }

    @Override
    public final void g() {
    }
}

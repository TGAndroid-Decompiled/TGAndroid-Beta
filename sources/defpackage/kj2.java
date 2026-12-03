package defpackage;
public final class kj2 implements jy9 {
    public final lj2 a;
    public final hy9 b;
    public final int c;
    public boolean d;
    public final lj2 e;

    public kj2(lj2 lj2Var, lj2 lj2Var2, hy9 hy9Var, int i) {
        this.e = lj2Var;
        this.a = lj2Var2;
        this.b = hy9Var;
        this.c = i;
    }

    @Override
    public final int a() {
        return 0;
    }

    public final void b() {
        if (!this.d) {
            lj2 lj2Var = this.e;
            wp wpVar = lj2Var.h;
            int[] iArr = lj2Var.b;
            int i = this.c;
            wpVar.i(iArr[i], lj2Var.c[i], 0, null, lj2Var.K);
            this.d = true;
        }
    }

    @Override
    public final boolean i() {
        lj2 lj2Var = this.e;
        if (!lj2Var.y() && this.b.A(lj2Var.S)) {
            return true;
        }
        return false;
    }

    @Override
    public final int m(long j) {
        lj2 lj2Var = this.e;
        if (lj2Var.y()) {
            return 0;
        }
        boolean z = lj2Var.S;
        hy9 hy9Var = this.b;
        int x = hy9Var.x(j, z);
        nh0 nh0Var = lj2Var.M;
        if (nh0Var != null) {
            x = Math.min(x, nh0Var.d(this.c + 1) - hy9Var.v());
        }
        hy9Var.L(x);
        if (x > 0) {
            b();
        }
        return x;
    }

    @Override
    public final int p(dm4 dm4Var, rb3 rb3Var, int i) {
        lj2 lj2Var = this.e;
        if (!lj2Var.y()) {
            nh0 nh0Var = lj2Var.M;
            hy9 hy9Var = this.b;
            if (nh0Var != null && nh0Var.d(this.c + 1) <= hy9Var.v()) {
                return -3;
            }
            b();
            return hy9Var.F(dm4Var, rb3Var, i, lj2Var.S);
        }
        return -3;
    }

    @Override
    public final void g() {
    }
}

package defpackage;
public final class jm2 implements caa {
    public final km2 a;
    public final aaa b;
    public final int c;
    public boolean d;
    public final km2 e;

    public jm2(km2 km2Var, km2 km2Var2, aaa aaaVar, int i) {
        this.e = km2Var;
        this.a = km2Var2;
        this.b = aaaVar;
        this.c = i;
    }

    @Override
    public final int a() {
        return 0;
    }

    public final void b() {
        if (!this.d) {
            km2 km2Var = this.e;
            lr lrVar = km2Var.h;
            int[] iArr = km2Var.b;
            int i = this.c;
            lrVar.j(iArr[i], km2Var.c[i], 0, null, km2Var.N);
            this.d = true;
        }
    }

    @Override
    public final boolean j() {
        km2 km2Var = this.e;
        if (!km2Var.A() && this.b.A(km2Var.V)) {
            return true;
        }
        return false;
    }

    @Override
    public final int o(long j) {
        km2 km2Var = this.e;
        if (km2Var.A()) {
            return 0;
        }
        boolean z = km2Var.V;
        aaa aaaVar = this.b;
        int x = aaaVar.x(j, z);
        lj0 lj0Var = km2Var.P;
        if (lj0Var != null) {
            x = Math.min(x, lj0Var.d(this.c + 1) - aaaVar.v());
        }
        aaaVar.L(x);
        if (x > 0) {
            b();
        }
        return x;
    }

    @Override
    public final int r(yi4 yi4Var, ze3 ze3Var, int i) {
        km2 km2Var = this.e;
        if (!km2Var.A()) {
            lj0 lj0Var = km2Var.P;
            aaa aaaVar = this.b;
            if (lj0Var != null && lj0Var.d(this.c + 1) <= aaaVar.v()) {
                return -3;
            }
            b();
            return aaaVar.F(yi4Var, ze3Var, i, km2Var.V);
        }
        return -3;
    }

    @Override
    public final void g() {
    }
}

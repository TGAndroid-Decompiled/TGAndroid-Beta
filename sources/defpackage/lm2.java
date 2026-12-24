package defpackage;
public final class lm2 implements cba {
    public final mm2 a;
    public final aba b;
    public final int c;
    public boolean d;
    public final mm2 e;

    public lm2(mm2 mm2Var, mm2 mm2Var2, aba abaVar, int i) {
        this.e = mm2Var;
        this.a = mm2Var2;
        this.b = abaVar;
        this.c = i;
    }

    @Override
    public final int a() {
        return 0;
    }

    public final void b() {
        if (!this.d) {
            mm2 mm2Var = this.e;
            lr lrVar = mm2Var.h;
            int[] iArr = mm2Var.b;
            int i = this.c;
            lrVar.j(iArr[i], mm2Var.c[i], 0, null, mm2Var.N);
            this.d = true;
        }
    }

    @Override
    public final boolean j() {
        mm2 mm2Var = this.e;
        if (!mm2Var.A() && this.b.A(mm2Var.V)) {
            return true;
        }
        return false;
    }

    @Override
    public final int o(long j) {
        mm2 mm2Var = this.e;
        if (mm2Var.A()) {
            return 0;
        }
        boolean z = mm2Var.V;
        aba abaVar = this.b;
        int x = abaVar.x(j, z);
        lj0 lj0Var = mm2Var.P;
        if (lj0Var != null) {
            x = Math.min(x, lj0Var.d(this.c + 1) - abaVar.v());
        }
        abaVar.L(x);
        if (x > 0) {
            b();
        }
        return x;
    }

    @Override
    public final int r(aj4 aj4Var, bf3 bf3Var, int i) {
        mm2 mm2Var = this.e;
        if (!mm2Var.A()) {
            lj0 lj0Var = mm2Var.P;
            aba abaVar = this.b;
            if (lj0Var != null && lj0Var.d(this.c + 1) <= abaVar.v()) {
                return -3;
            }
            b();
            return abaVar.F(aj4Var, bf3Var, i, mm2Var.V);
        }
        return -3;
    }

    @Override
    public final void g() {
    }
}

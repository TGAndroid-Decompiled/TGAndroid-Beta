package defpackage;
public final class fk2 implements t3a {
    public final gk2 a;
    public final r3a b;
    public final int c;
    public boolean d;
    public final gk2 e;

    public fk2(gk2 gk2Var, gk2 gk2Var2, r3a r3aVar, int i) {
        this.e = gk2Var;
        this.a = gk2Var2;
        this.b = r3aVar;
        this.c = i;
    }

    @Override
    public final int a() {
        return 0;
    }

    public final void b() {
        if (!this.d) {
            gk2 gk2Var = this.e;
            kq kqVar = gk2Var.h;
            int[] iArr = gk2Var.b;
            int i = this.c;
            kqVar.i(iArr[i], gk2Var.c[i], 0, null, gk2Var.K);
            this.d = true;
        }
    }

    @Override
    public final boolean j() {
        gk2 gk2Var = this.e;
        if (!gk2Var.A() && this.b.A(gk2Var.S)) {
            return true;
        }
        return false;
    }

    @Override
    public final int o(long j) {
        gk2 gk2Var = this.e;
        if (gk2Var.A()) {
            return 0;
        }
        boolean z = gk2Var.S;
        r3a r3aVar = this.b;
        int x = r3aVar.x(j, z);
        zh0 zh0Var = gk2Var.M;
        if (zh0Var != null) {
            x = Math.min(x, zh0Var.e(this.c + 1) - r3aVar.v());
        }
        r3aVar.L(x);
        if (x > 0) {
            b();
        }
        return x;
    }

    @Override
    public final int r(fn4 fn4Var, ic3 ic3Var, int i) {
        gk2 gk2Var = this.e;
        if (!gk2Var.A()) {
            zh0 zh0Var = gk2Var.M;
            r3a r3aVar = this.b;
            if (zh0Var != null && zh0Var.e(this.c + 1) <= r3aVar.v()) {
                return -3;
            }
            b();
            return r3aVar.F(fn4Var, ic3Var, i, gk2Var.S);
        }
        return -3;
    }

    @Override
    public final void f() {
    }
}

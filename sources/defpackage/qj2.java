package defpackage;
public final class qj2 implements y2a {
    public final rj2 a;
    public final w2a b;
    public final int c;
    public boolean d;
    public final rj2 e;

    public qj2(rj2 rj2Var, rj2 rj2Var2, w2a w2aVar, int i) {
        this.e = rj2Var;
        this.a = rj2Var2;
        this.b = w2aVar;
        this.c = i;
    }

    @Override
    public final int a() {
        return 0;
    }

    public final void b() {
        if (!this.d) {
            rj2 rj2Var = this.e;
            wq wqVar = rj2Var.h;
            int[] iArr = rj2Var.b;
            int i = this.c;
            wqVar.i(iArr[i], rj2Var.c[i], 0, null, rj2Var.N);
            this.d = true;
        }
    }

    @Override
    public final boolean d() {
        rj2 rj2Var = this.e;
        if (!rj2Var.z() && this.b.A(rj2Var.V)) {
            return true;
        }
        return false;
    }

    @Override
    public final int o(long j) {
        rj2 rj2Var = this.e;
        if (rj2Var.z()) {
            return 0;
        }
        boolean z = rj2Var.V;
        w2a w2aVar = this.b;
        int x = w2aVar.x(j, z);
        pi0 pi0Var = rj2Var.P;
        if (pi0Var != null) {
            x = Math.min(x, pi0Var.d(this.c + 1) - w2aVar.v());
        }
        w2aVar.L(x);
        if (x > 0) {
            b();
        }
        return x;
    }

    @Override
    public final int p(ey3 ey3Var, xb3 xb3Var, int i) {
        rj2 rj2Var = this.e;
        if (!rj2Var.z()) {
            pi0 pi0Var = rj2Var.P;
            w2a w2aVar = this.b;
            if (pi0Var != null && pi0Var.d(this.c + 1) <= w2aVar.v()) {
                return -3;
            }
            b();
            return w2aVar.F(ey3Var, xb3Var, i, rj2Var.V);
        }
        return -3;
    }

    @Override
    public final void e() {
    }
}

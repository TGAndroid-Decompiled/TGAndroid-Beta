package defpackage;
public final class pj2 implements f1a {
    public final qj2 a;
    public final d1a b;
    public final int c;
    public boolean d;
    public final qj2 e;

    public pj2(qj2 qj2Var, qj2 qj2Var2, d1a d1aVar, int i) {
        this.e = qj2Var;
        this.a = qj2Var2;
        this.b = d1aVar;
        this.c = i;
    }

    @Override
    public final int a() {
        return 0;
    }

    public final void b() {
        if (!this.d) {
            qj2 qj2Var = this.e;
            wq wqVar = qj2Var.h;
            int[] iArr = qj2Var.b;
            int i = this.c;
            wqVar.i(iArr[i], qj2Var.c[i], 0, null, qj2Var.N);
            this.d = true;
        }
    }

    @Override
    public final boolean d() {
        qj2 qj2Var = this.e;
        if (!qj2Var.z() && this.b.A(qj2Var.V)) {
            return true;
        }
        return false;
    }

    @Override
    public final int o(long j) {
        qj2 qj2Var = this.e;
        if (qj2Var.z()) {
            return 0;
        }
        boolean z = qj2Var.V;
        d1a d1aVar = this.b;
        int x = d1aVar.x(j, z);
        pi0 pi0Var = qj2Var.P;
        if (pi0Var != null) {
            x = Math.min(x, pi0Var.d(this.c + 1) - d1aVar.v());
        }
        d1aVar.L(x);
        if (x > 0) {
            b();
        }
        return x;
    }

    @Override
    public final int p(dy3 dy3Var, wb3 wb3Var, int i) {
        qj2 qj2Var = this.e;
        if (!qj2Var.z()) {
            pi0 pi0Var = qj2Var.P;
            d1a d1aVar = this.b;
            if (pi0Var != null && pi0Var.d(this.c + 1) <= d1aVar.v()) {
                return -3;
            }
            b();
            return d1aVar.F(dy3Var, wb3Var, i, qj2Var.V);
        }
        return -3;
    }

    @Override
    public final void e() {
    }
}

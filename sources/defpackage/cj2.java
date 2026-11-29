package defpackage;
public final class cj2 implements tv9 {
    public final dj2 a;
    public final rv9 b;
    public final int c;
    public boolean d;
    public final dj2 e;

    public cj2(dj2 dj2Var, dj2 dj2Var2, rv9 rv9Var, int i) {
        this.e = dj2Var;
        this.a = dj2Var2;
        this.b = rv9Var;
        this.c = i;
    }

    @Override
    public final int a() {
        return 0;
    }

    public final void b() {
        if (!this.d) {
            dj2 dj2Var = this.e;
            kq kqVar = dj2Var.h;
            int[] iArr = dj2Var.b;
            int i = this.c;
            kqVar.i(iArr[i], dj2Var.c[i], 0, null, dj2Var.K);
            this.d = true;
        }
    }

    @Override
    public final boolean i() {
        dj2 dj2Var = this.e;
        if (!dj2Var.y() && this.b.A(dj2Var.S)) {
            return true;
        }
        return false;
    }

    @Override
    public final int m(long j) {
        dj2 dj2Var = this.e;
        if (dj2Var.y()) {
            return 0;
        }
        boolean z = dj2Var.S;
        rv9 rv9Var = this.b;
        int x = rv9Var.x(j, z);
        qh0 qh0Var = dj2Var.M;
        if (qh0Var != null) {
            x = Math.min(x, qh0Var.e(this.c + 1) - rv9Var.v());
        }
        rv9Var.L(x);
        if (x > 0) {
            b();
        }
        return x;
    }

    @Override
    public final int p(pk4 pk4Var, ab3 ab3Var, int i) {
        dj2 dj2Var = this.e;
        if (!dj2Var.y()) {
            qh0 qh0Var = dj2Var.M;
            rv9 rv9Var = this.b;
            if (qh0Var != null && qh0Var.e(this.c + 1) <= rv9Var.v()) {
                return -3;
            }
            b();
            return rv9Var.F(pk4Var, ab3Var, i, dj2Var.S);
        }
        return -3;
    }

    @Override
    public final void g() {
    }
}

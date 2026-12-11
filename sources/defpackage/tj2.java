package defpackage;
public final class tj2 implements o0a {
    public final uj2 a;
    public final m0a b;
    public final int c;
    public boolean d;
    public final uj2 e;

    public tj2(uj2 uj2Var, uj2 uj2Var2, m0a m0aVar, int i) {
        this.e = uj2Var;
        this.a = uj2Var2;
        this.b = m0aVar;
        this.c = i;
    }

    @Override
    public final int a() {
        return 0;
    }

    public final void b() {
        if (!this.d) {
            uj2 uj2Var = this.e;
            jq jqVar = uj2Var.h;
            int[] iArr = uj2Var.b;
            int i = this.c;
            jqVar.i(iArr[i], uj2Var.c[i], 0, null, uj2Var.K);
            this.d = true;
        }
    }

    @Override
    public final boolean j() {
        uj2 uj2Var = this.e;
        if (!uj2Var.y() && this.b.A(uj2Var.S)) {
            return true;
        }
        return false;
    }

    @Override
    public final int n(long j) {
        uj2 uj2Var = this.e;
        if (uj2Var.y()) {
            return 0;
        }
        boolean z = uj2Var.S;
        m0a m0aVar = this.b;
        int x = m0aVar.x(j, z);
        zh0 zh0Var = uj2Var.M;
        if (zh0Var != null) {
            x = Math.min(x, zh0Var.e(this.c + 1) - m0aVar.v());
        }
        m0aVar.L(x);
        if (x > 0) {
            b();
        }
        return x;
    }

    @Override
    public final int r(bq4 bq4Var, zb3 zb3Var, int i) {
        uj2 uj2Var = this.e;
        if (!uj2Var.y()) {
            zh0 zh0Var = uj2Var.M;
            m0a m0aVar = this.b;
            if (zh0Var != null && zh0Var.e(this.c + 1) <= m0aVar.v()) {
                return -3;
            }
            b();
            return m0aVar.F(bq4Var, zb3Var, i, uj2Var.S);
        }
        return -3;
    }

    @Override
    public final void f() {
    }
}

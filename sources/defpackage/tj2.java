package defpackage;
public final class tj2 implements x0a {
    public final uj2 a;
    public final v0a b;
    public final int c;
    public boolean d;
    public final uj2 e;

    public tj2(uj2 uj2Var, uj2 uj2Var2, v0a v0aVar, int i) {
        this.e = uj2Var;
        this.a = uj2Var2;
        this.b = v0aVar;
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
        v0a v0aVar = this.b;
        int x = v0aVar.x(j, z);
        yh0 yh0Var = uj2Var.M;
        if (yh0Var != null) {
            x = Math.min(x, yh0Var.e(this.c + 1) - v0aVar.v());
        }
        v0aVar.L(x);
        if (x > 0) {
            b();
        }
        return x;
    }

    @Override
    public final int o(dq4 dq4Var, bc3 bc3Var, int i) {
        uj2 uj2Var = this.e;
        if (!uj2Var.y()) {
            yh0 yh0Var = uj2Var.M;
            v0a v0aVar = this.b;
            if (yh0Var != null && yh0Var.e(this.c + 1) <= v0aVar.v()) {
                return -3;
            }
            b();
            return v0aVar.F(dq4Var, bc3Var, i, uj2Var.S);
        }
        return -3;
    }

    @Override
    public final void f() {
    }
}

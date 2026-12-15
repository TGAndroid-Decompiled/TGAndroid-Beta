package defpackage;
public final class fk2 implements a2a {
    public final gk2 a;
    public final y1a b;
    public final int c;
    public boolean d;
    public final gk2 e;

    public fk2(gk2 gk2Var, gk2 gk2Var2, y1a y1aVar, int i) {
        this.e = gk2Var;
        this.a = gk2Var2;
        this.b = y1aVar;
        this.c = i;
    }

    @Override
    public final int a() {
        return 0;
    }

    public final void c() {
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
        if (!gk2Var.B() && this.b.A(gk2Var.S)) {
            return true;
        }
        return false;
    }

    @Override
    public final int o(long j) {
        gk2 gk2Var = this.e;
        if (gk2Var.B()) {
            return 0;
        }
        boolean z = gk2Var.S;
        y1a y1aVar = this.b;
        int x = y1aVar.x(j, z);
        zh0 zh0Var = gk2Var.M;
        if (zh0Var != null) {
            x = Math.min(x, zh0Var.e(this.c + 1) - y1aVar.v());
        }
        y1aVar.L(x);
        if (x > 0) {
            c();
        }
        return x;
    }

    @Override
    public final int t(rq4 rq4Var, nc3 nc3Var, int i) {
        gk2 gk2Var = this.e;
        if (!gk2Var.B()) {
            zh0 zh0Var = gk2Var.M;
            y1a y1aVar = this.b;
            if (zh0Var != null && zh0Var.e(this.c + 1) <= y1aVar.v()) {
                return -3;
            }
            c();
            return y1aVar.F(rq4Var, nc3Var, i, gk2Var.S);
        }
        return -3;
    }

    @Override
    public final void b() {
    }
}

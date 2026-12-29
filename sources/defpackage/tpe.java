package defpackage;
public final class tpe implements m17, l17 {
    public final m17 a;
    public final long b;
    public l17 c;

    public tpe(m17 m17Var, long j) {
        this.a = m17Var;
        this.b = j;
    }

    @Override
    public final long b(long j) {
        long j2;
        int i = (j > Long.MIN_VALUE ? 1 : (j == Long.MIN_VALUE ? 0 : -1));
        long j3 = this.b;
        if (i == 0) {
            j2 = Long.MIN_VALUE;
        } else {
            j2 = j - j3;
        }
        long b = this.a.b(j2);
        if (b == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return b + j3;
    }

    @Override
    public final void d(m17 m17Var) {
        l17 l17Var = this.c;
        l17Var.getClass();
        l17Var.d(this);
    }

    @Override
    public final boolean f() {
        return this.a.f();
    }

    @Override
    public final long g(sa4[] sa4VarArr, boolean[] zArr, y2a[] y2aVarArr, boolean[] zArr2, long j) {
        y2a[] y2aVarArr2 = new y2a[y2aVarArr.length];
        int i = 0;
        while (true) {
            y2a y2aVar = null;
            if (i >= y2aVarArr.length) {
                break;
            }
            spe speVar = (spe) y2aVarArr[i];
            if (speVar != null) {
                y2aVar = speVar.a;
            }
            y2aVarArr2[i] = y2aVar;
            i++;
        }
        m17 m17Var = this.a;
        long j2 = this.b;
        long g = m17Var.g(sa4VarArr, zArr, y2aVarArr2, zArr2, j - j2);
        for (int i2 = 0; i2 < y2aVarArr.length; i2++) {
            y2a y2aVar2 = y2aVarArr2[i2];
            if (y2aVar2 == null) {
                y2aVarArr[i2] = null;
            } else {
                y2a y2aVar3 = y2aVarArr[i2];
                if (y2aVar3 == null || ((spe) y2aVar3).a != y2aVar2) {
                    y2aVarArr[i2] = new spe(y2aVar2, j2);
                }
            }
        }
        return g + j2;
    }

    @Override
    public final void h() {
        String str = lbf.a;
        this.a.h();
    }

    @Override
    public final long j() {
        long j = this.a.j();
        if (j == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return j + this.b;
    }

    @Override
    public final long k(long j, c9a c9aVar) {
        long j2 = this.b;
        return this.a.k(j - j2, c9aVar) + j2;
    }

    @Override
    public final void l() {
        this.a.l();
    }

    @Override
    public final long m(long j) {
        long j2 = this.b;
        return this.a.m(j - j2) + j2;
    }

    @Override
    public final void n(long j) {
        this.a.n(j - this.b);
    }

    @Override
    public final void p(iia iiaVar) {
        m17 m17Var = (m17) iiaVar;
        l17 l17Var = this.c;
        l17Var.getClass();
        l17Var.p(this);
    }

    @Override
    public final long q() {
        long q = this.a.q();
        if (q == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return q + this.b;
    }

    @Override
    public final void r(l17 l17Var, long j) {
        this.c = l17Var;
        this.a.r(this, j - this.b);
    }

    @Override
    public final b0f s() {
        return this.a.s();
    }

    @Override
    public final boolean t(wh6 wh6Var) {
        ?? obj = new Object();
        long j = wh6Var.a;
        obj.b = wh6Var.b;
        obj.c = wh6Var.c;
        obj.a = j - this.b;
        return this.a.t(new wh6(obj));
    }

    @Override
    public final long u() {
        long u = this.a.u();
        if (u == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return u + this.b;
    }

    @Override
    public final void v(long j) {
        this.a.v(j - this.b);
    }
}

package defpackage;
public final class kt6 implements m17, l17 {
    public final h77 a;
    public final long b;
    public final cl2 c;
    public ri0 d;
    public m17 e;
    public l17 f;
    public long h = -9223372036854775807L;
    public boolean n;

    public kt6(h77 h77Var, cl2 cl2Var, long j) {
        this.a = h77Var;
        this.c = cl2Var;
        this.b = j;
    }

    public final void a(h77 h77Var) {
        long j = this.h;
        if (j == -9223372036854775807L) {
            j = this.b;
        }
        ri0 ri0Var = this.d;
        ri0Var.getClass();
        m17 c = ri0Var.c(h77Var, this.c, j);
        this.e = c;
        if (this.n) {
            c.h();
        }
        if (this.f != null) {
            this.e.r(this, j);
        }
    }

    @Override
    public final long b(long j) {
        m17 m17Var = this.e;
        if (m17Var != null) {
            return m17Var.b(j);
        }
        return Long.MIN_VALUE;
    }

    @Override
    public final void d(m17 m17Var) {
        l17 l17Var = this.f;
        String str = lbf.a;
        l17Var.d(this);
    }

    @Override
    public final boolean f() {
        m17 m17Var = this.e;
        if (m17Var != null && m17Var.f()) {
            return true;
        }
        return false;
    }

    @Override
    public final long g(sa4[] sa4VarArr, boolean[] zArr, y2a[] y2aVarArr, boolean[] zArr2, long j) {
        long j2 = this.h;
        if (j2 != -9223372036854775807L && j == this.b) {
            j = j2;
        }
        this.h = -9223372036854775807L;
        m17 m17Var = this.e;
        String str = lbf.a;
        return m17Var.g(sa4VarArr, zArr, y2aVarArr, zArr2, j);
    }

    @Override
    public final void h() {
        this.n = true;
        m17 m17Var = this.e;
        if (m17Var != null) {
            m17Var.h();
        }
    }

    @Override
    public final long j() {
        m17 m17Var = this.e;
        String str = lbf.a;
        return m17Var.j();
    }

    @Override
    public final long k(long j, c9a c9aVar) {
        m17 m17Var = this.e;
        String str = lbf.a;
        return m17Var.k(j, c9aVar);
    }

    @Override
    public final void l() {
        m17 m17Var = this.e;
        if (m17Var != null) {
            m17Var.l();
            return;
        }
        ri0 ri0Var = this.d;
        if (ri0Var != null) {
            ri0Var.k();
        }
    }

    @Override
    public final long m(long j) {
        m17 m17Var = this.e;
        String str = lbf.a;
        return m17Var.m(j);
    }

    @Override
    public final void n(long j) {
        m17 m17Var = this.e;
        String str = lbf.a;
        m17Var.n(j);
    }

    @Override
    public final void p(iia iiaVar) {
        m17 m17Var = (m17) iiaVar;
        l17 l17Var = this.f;
        String str = lbf.a;
        l17Var.p(this);
    }

    @Override
    public final long q() {
        m17 m17Var = this.e;
        String str = lbf.a;
        return m17Var.q();
    }

    @Override
    public final void r(l17 l17Var, long j) {
        this.f = l17Var;
        m17 m17Var = this.e;
        if (m17Var != null) {
            long j2 = this.h;
            if (j2 == -9223372036854775807L) {
                j2 = this.b;
            }
            m17Var.r(this, j2);
        }
    }

    @Override
    public final b0f s() {
        m17 m17Var = this.e;
        String str = lbf.a;
        return m17Var.s();
    }

    @Override
    public final boolean t(wh6 wh6Var) {
        m17 m17Var = this.e;
        if (m17Var != null && m17Var.t(wh6Var)) {
            return true;
        }
        return false;
    }

    @Override
    public final long u() {
        m17 m17Var = this.e;
        String str = lbf.a;
        return m17Var.u();
    }

    @Override
    public final void v(long j) {
        m17 m17Var = this.e;
        String str = lbf.a;
        m17Var.v(j);
    }
}

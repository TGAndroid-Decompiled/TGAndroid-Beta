package defpackage;
public final class uy6 implements u67, t67 {
    public final qc7 a;
    public final long b;
    public final z63 c;
    public nj0 d;
    public u67 e;
    public t67 f;
    public long h = -9223372036854775807L;
    public boolean n;

    public uy6(qc7 qc7Var, z63 z63Var, long j) {
        this.a = qc7Var;
        this.c = z63Var;
        this.b = j;
    }

    @Override
    public final void R(zpa zpaVar) {
        u67 u67Var = (u67) zpaVar;
        t67 t67Var = this.f;
        String str = swc.a;
        t67Var.R(this);
    }

    public final void a(qc7 qc7Var) {
        long j = this.h;
        if (j == -9223372036854775807L) {
            j = this.b;
        }
        nj0 nj0Var = this.d;
        nj0Var.getClass();
        u67 c = nj0Var.c(qc7Var, this.c, j);
        this.e = c;
        if (this.n) {
            c.e();
        }
        if (this.f != null) {
            this.e.q(this, j);
        }
    }

    @Override
    public final long b(long j) {
        u67 u67Var = this.e;
        if (u67Var != null) {
            return u67Var.b(j);
        }
        return Long.MIN_VALUE;
    }

    @Override
    public final long d(le4[] le4VarArr, boolean[] zArr, caa[] caaVarArr, boolean[] zArr2, long j) {
        long j2 = this.h;
        if (j2 != -9223372036854775807L && j == this.b) {
            j = j2;
        }
        this.h = -9223372036854775807L;
        u67 u67Var = this.e;
        String str = swc.a;
        return u67Var.d(le4VarArr, zArr, caaVarArr, zArr2, j);
    }

    @Override
    public final void e() {
        this.n = true;
        u67 u67Var = this.e;
        if (u67Var != null) {
            u67Var.e();
        }
    }

    @Override
    public final boolean f() {
        u67 u67Var = this.e;
        if (u67Var != null && u67Var.f()) {
            return true;
        }
        return false;
    }

    @Override
    public final long h() {
        u67 u67Var = this.e;
        String str = swc.a;
        return u67Var.h();
    }

    @Override
    public final long i(long j, jga jgaVar) {
        u67 u67Var = this.e;
        String str = swc.a;
        return u67Var.i(j, jgaVar);
    }

    @Override
    public final void k() {
        u67 u67Var = this.e;
        if (u67Var != null) {
            u67Var.k();
            return;
        }
        nj0 nj0Var = this.d;
        if (nj0Var != null) {
            nj0Var.k();
        }
    }

    @Override
    public final long m(long j) {
        u67 u67Var = this.e;
        String str = swc.a;
        return u67Var.m(j);
    }

    @Override
    public final void n(long j) {
        u67 u67Var = this.e;
        String str = swc.a;
        u67Var.n(j);
    }

    @Override
    public final long p() {
        u67 u67Var = this.e;
        String str = swc.a;
        return u67Var.p();
    }

    @Override
    public final void q(t67 t67Var, long j) {
        this.f = t67Var;
        u67 u67Var = this.e;
        if (u67Var != null) {
            long j2 = this.h;
            if (j2 == -9223372036854775807L) {
                j2 = this.b;
            }
            u67Var.q(this, j2);
        }
    }

    @Override
    public final void r(u67 u67Var) {
        t67 t67Var = this.f;
        String str = swc.a;
        t67Var.r(this);
    }

    @Override
    public final ilc s() {
        u67 u67Var = this.e;
        String str = swc.a;
        return u67Var.s();
    }

    @Override
    public final boolean t(co6 co6Var) {
        u67 u67Var = this.e;
        if (u67Var != null && u67Var.t(co6Var)) {
            return true;
        }
        return false;
    }

    @Override
    public final long v() {
        u67 u67Var = this.e;
        String str = swc.a;
        return u67Var.v();
    }

    @Override
    public final void w(long j) {
        u67 u67Var = this.e;
        String str = swc.a;
        u67Var.w(j);
    }
}

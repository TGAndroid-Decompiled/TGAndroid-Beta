package defpackage;
public final class hp6 implements tx6, sx6 {
    public final r37 a;
    public final long b;
    public final n17 c;
    public ph0 d;
    public tx6 e;
    public sx6 f;
    public long h = -9223372036854775807L;
    public boolean n;

    public hp6(r37 r37Var, n17 n17Var, long j) {
        this.a = r37Var;
        this.c = n17Var;
        this.b = j;
    }

    @Override
    public final void a(tx6 tx6Var) {
        sx6 sx6Var = this.f;
        String str = gic.a;
        sx6Var.a(this);
    }

    public final void b(r37 r37Var) {
        long j = this.h;
        if (j == -9223372036854775807L) {
            j = this.b;
        }
        ph0 ph0Var = this.d;
        ph0Var.getClass();
        tx6 c = ph0Var.c(r37Var, this.c, j);
        this.e = c;
        if (this.n) {
            c.d();
        }
        if (this.f != null) {
            this.e.o(this, j);
        }
    }

    @Override
    public final long c(f94[] f94VarArr, boolean[] zArr, jy9[] jy9VarArr, boolean[] zArr2, long j) {
        long j2 = this.h;
        if (j2 != -9223372036854775807L && j == this.b) {
            j = j2;
        }
        this.h = -9223372036854775807L;
        tx6 tx6Var = this.e;
        String str = gic.a;
        return tx6Var.c(f94VarArr, zArr, jy9VarArr, zArr2, j);
    }

    @Override
    public final void d() {
        this.n = true;
        tx6 tx6Var = this.e;
        if (tx6Var != null) {
            tx6Var.d();
        }
    }

    @Override
    public final long e() {
        tx6 tx6Var = this.e;
        String str = gic.a;
        return tx6Var.e();
    }

    @Override
    public final boolean f() {
        tx6 tx6Var = this.e;
        if (tx6Var != null && tx6Var.f()) {
            return true;
        }
        return false;
    }

    @Override
    public final long h(long j, k4a k4aVar) {
        tx6 tx6Var = this.e;
        String str = gic.a;
        return tx6Var.h(j, k4aVar);
    }

    @Override
    public final void j() {
        tx6 tx6Var = this.e;
        if (tx6Var != null) {
            tx6Var.j();
            return;
        }
        ph0 ph0Var = this.d;
        if (ph0Var != null) {
            ph0Var.k();
        }
    }

    @Override
    public final long k(long j) {
        tx6 tx6Var = this.e;
        String str = gic.a;
        return tx6Var.k(j);
    }

    @Override
    public final void l(long j) {
        tx6 tx6Var = this.e;
        String str = gic.a;
        tx6Var.l(j);
    }

    @Override
    public final long n() {
        tx6 tx6Var = this.e;
        String str = gic.a;
        return tx6Var.n();
    }

    @Override
    public final void o(sx6 sx6Var, long j) {
        this.f = sx6Var;
        tx6 tx6Var = this.e;
        if (tx6Var != null) {
            long j2 = this.h;
            if (j2 == -9223372036854775807L) {
                j2 = this.b;
            }
            tx6Var.o(this, j2);
        }
    }

    @Override
    public final r7c q() {
        tx6 tx6Var = this.e;
        String str = gic.a;
        return tx6Var.q();
    }

    @Override
    public final boolean r(we6 we6Var) {
        tx6 tx6Var = this.e;
        if (tx6Var != null && tx6Var.r(we6Var)) {
            return true;
        }
        return false;
    }

    @Override
    public final long s() {
        tx6 tx6Var = this.e;
        String str = gic.a;
        return tx6Var.s();
    }

    @Override
    public final void t(uda udaVar) {
        tx6 tx6Var = (tx6) udaVar;
        sx6 sx6Var = this.f;
        String str = gic.a;
        sx6Var.t(this);
    }

    @Override
    public final void u(long j) {
        tx6 tx6Var = this.e;
        String str = gic.a;
        tx6Var.u(j);
    }
}

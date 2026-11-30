package defpackage;
public final class rn6 implements ew6, dw6 {
    public final a27 a;
    public final long b;
    public final wz6 c;
    public rg0 d;
    public ew6 e;
    public dw6 f;
    public long h = -9223372036854775807L;
    public boolean n;

    public rn6(a27 a27Var, wz6 wz6Var, long j) {
        this.a = a27Var;
        this.c = wz6Var;
        this.b = j;
    }

    @Override
    public final void a(ew6 ew6Var) {
        dw6 dw6Var = this.f;
        String str = egc.a;
        dw6Var.a(this);
    }

    public final void b(a27 a27Var) {
        long j = this.h;
        if (j == -9223372036854775807L) {
            j = this.b;
        }
        rg0 rg0Var = this.d;
        rg0Var.getClass();
        ew6 c = rg0Var.c(a27Var, this.c, j);
        this.e = c;
        if (this.n) {
            c.d();
        }
        if (this.f != null) {
            this.e.p(this, j);
        }
    }

    @Override
    public final long c(p74[] p74VarArr, boolean[] zArr, rw9[] rw9VarArr, boolean[] zArr2, long j) {
        long j2 = this.h;
        if (j2 != -9223372036854775807L && j == this.b) {
            j = j2;
        }
        this.h = -9223372036854775807L;
        ew6 ew6Var = this.e;
        String str = egc.a;
        return ew6Var.c(p74VarArr, zArr, rw9VarArr, zArr2, j);
    }

    @Override
    public final void d() {
        this.n = true;
        ew6 ew6Var = this.e;
        if (ew6Var != null) {
            ew6Var.d();
        }
    }

    @Override
    public final boolean e() {
        ew6 ew6Var = this.e;
        if (ew6Var != null && ew6Var.e()) {
            return true;
        }
        return false;
    }

    @Override
    public final long f() {
        ew6 ew6Var = this.e;
        String str = egc.a;
        return ew6Var.f();
    }

    @Override
    public final void h(bca bcaVar) {
        ew6 ew6Var = (ew6) bcaVar;
        dw6 dw6Var = this.f;
        String str = egc.a;
        dw6Var.h(this);
    }

    @Override
    public final long i(long j, s2a s2aVar) {
        ew6 ew6Var = this.e;
        String str = egc.a;
        return ew6Var.i(j, s2aVar);
    }

    @Override
    public final void k() {
        ew6 ew6Var = this.e;
        if (ew6Var != null) {
            ew6Var.k();
            return;
        }
        rg0 rg0Var = this.d;
        if (rg0Var != null) {
            rg0Var.k();
        }
    }

    @Override
    public final long l(long j) {
        ew6 ew6Var = this.e;
        String str = egc.a;
        return ew6Var.l(j);
    }

    @Override
    public final void m(long j) {
        ew6 ew6Var = this.e;
        String str = egc.a;
        ew6Var.m(j);
    }

    @Override
    public final long o() {
        ew6 ew6Var = this.e;
        String str = egc.a;
        return ew6Var.o();
    }

    @Override
    public final void p(dw6 dw6Var, long j) {
        this.f = dw6Var;
        ew6 ew6Var = this.e;
        if (ew6Var != null) {
            long j2 = this.h;
            if (j2 == -9223372036854775807L) {
                j2 = this.b;
            }
            ew6Var.p(this, j2);
        }
    }

    @Override
    public final s5c q() {
        ew6 ew6Var = this.e;
        String str = egc.a;
        return ew6Var.q();
    }

    @Override
    public final boolean r(fd6 fd6Var) {
        ew6 ew6Var = this.e;
        if (ew6Var != null && ew6Var.r(fd6Var)) {
            return true;
        }
        return false;
    }

    @Override
    public final long s() {
        ew6 ew6Var = this.e;
        String str = egc.a;
        return ew6Var.s();
    }

    @Override
    public final void t(long j) {
        ew6 ew6Var = this.e;
        String str = egc.a;
        ew6Var.t(j);
    }
}

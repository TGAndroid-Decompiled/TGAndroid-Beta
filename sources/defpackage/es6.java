package defpackage;
public final class es6 implements f07, e07 {
    public final c67 a;
    public final long b;
    public final y37 c;
    public bi0 d;
    public f07 e;
    public e07 f;
    public long h = -9223372036854775807L;
    public boolean n;

    public es6(c67 c67Var, y37 y37Var, long j) {
        this.a = c67Var;
        this.c = y37Var;
        this.b = j;
    }

    @Override
    public final void a(f07 f07Var) {
        e07 e07Var = this.f;
        String str = smc.a;
        e07Var.a(this);
    }

    public final void b(c67 c67Var) {
        long j = this.h;
        if (j == -9223372036854775807L) {
            j = this.b;
        }
        bi0 bi0Var = this.d;
        bi0Var.getClass();
        f07 c = bi0Var.c(c67Var, this.c, j);
        this.e = c;
        if (this.n) {
            c.f();
        }
        if (this.f != null) {
            this.e.q(this, j);
        }
    }

    @Override
    public final void c(lha lhaVar) {
        f07 f07Var = (f07) lhaVar;
        e07 e07Var = this.f;
        String str = smc.a;
        e07Var.c(this);
    }

    @Override
    public final boolean d() {
        f07 f07Var = this.e;
        if (f07Var != null && f07Var.d()) {
            return true;
        }
        return false;
    }

    @Override
    public final long e(da4[] da4VarArr, boolean[] zArr, a2a[] a2aVarArr, boolean[] zArr2, long j) {
        long j2 = this.h;
        if (j2 != -9223372036854775807L && j == this.b) {
            j = j2;
        }
        this.h = -9223372036854775807L;
        f07 f07Var = this.e;
        String str = smc.a;
        return f07Var.e(da4VarArr, zArr, a2aVarArr, zArr2, j);
    }

    @Override
    public final void f() {
        this.n = true;
        f07 f07Var = this.e;
        if (f07Var != null) {
            f07Var.f();
        }
    }

    @Override
    public final long g() {
        f07 f07Var = this.e;
        String str = smc.a;
        return f07Var.g();
    }

    @Override
    public final long h(long j, b8a b8aVar) {
        f07 f07Var = this.e;
        String str = smc.a;
        return f07Var.h(j, b8aVar);
    }

    @Override
    public final void k() {
        f07 f07Var = this.e;
        if (f07Var != null) {
            f07Var.k();
            return;
        }
        bi0 bi0Var = this.d;
        if (bi0Var != null) {
            bi0Var.k();
        }
    }

    @Override
    public final long m(long j) {
        f07 f07Var = this.e;
        String str = smc.a;
        return f07Var.m(j);
    }

    @Override
    public final void n(long j) {
        f07 f07Var = this.e;
        String str = smc.a;
        f07Var.n(j);
    }

    @Override
    public final long p() {
        f07 f07Var = this.e;
        String str = smc.a;
        return f07Var.p();
    }

    @Override
    public final void q(e07 e07Var, long j) {
        this.f = e07Var;
        f07 f07Var = this.e;
        if (f07Var != null) {
            long j2 = this.h;
            if (j2 == -9223372036854775807L) {
                j2 = this.b;
            }
            f07Var.q(this, j2);
        }
    }

    @Override
    public final ecc s() {
        f07 f07Var = this.e;
        String str = smc.a;
        return f07Var.s();
    }

    @Override
    public final boolean u(sh6 sh6Var) {
        f07 f07Var = this.e;
        if (f07Var != null && f07Var.u(sh6Var)) {
            return true;
        }
        return false;
    }

    @Override
    public final long v() {
        f07 f07Var = this.e;
        String str = smc.a;
        return f07Var.v();
    }

    @Override
    public final void w(long j) {
        f07 f07Var = this.e;
        String str = smc.a;
        f07Var.w(j);
    }
}

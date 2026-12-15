package defpackage;
public final class cs6 implements d07, c07 {
    public final a67 a;
    public final long b;
    public final w37 c;
    public bi0 d;
    public d07 e;
    public c07 f;
    public long h = -9223372036854775807L;
    public boolean n;

    public cs6(a67 a67Var, w37 w37Var, long j) {
        this.a = a67Var;
        this.c = w37Var;
        this.b = j;
    }

    @Override
    public final void a(d07 d07Var) {
        c07 c07Var = this.f;
        String str = pmc.a;
        c07Var.a(this);
    }

    public final void b(a67 a67Var) {
        long j = this.h;
        if (j == -9223372036854775807L) {
            j = this.b;
        }
        bi0 bi0Var = this.d;
        bi0Var.getClass();
        d07 c = bi0Var.c(a67Var, this.c, j);
        this.e = c;
        if (this.n) {
            c.f();
        }
        if (this.f != null) {
            this.e.q(this, j);
        }
    }

    @Override
    public final void c(jha jhaVar) {
        d07 d07Var = (d07) jhaVar;
        c07 c07Var = this.f;
        String str = pmc.a;
        c07Var.c(this);
    }

    @Override
    public final boolean d() {
        d07 d07Var = this.e;
        if (d07Var != null && d07Var.d()) {
            return true;
        }
        return false;
    }

    @Override
    public final long e(da4[] da4VarArr, boolean[] zArr, y1a[] y1aVarArr, boolean[] zArr2, long j) {
        long j2 = this.h;
        if (j2 != -9223372036854775807L && j == this.b) {
            j = j2;
        }
        this.h = -9223372036854775807L;
        d07 d07Var = this.e;
        String str = pmc.a;
        return d07Var.e(da4VarArr, zArr, y1aVarArr, zArr2, j);
    }

    @Override
    public final void f() {
        this.n = true;
        d07 d07Var = this.e;
        if (d07Var != null) {
            d07Var.f();
        }
    }

    @Override
    public final long g() {
        d07 d07Var = this.e;
        String str = pmc.a;
        return d07Var.g();
    }

    @Override
    public final long h(long j, z7a z7aVar) {
        d07 d07Var = this.e;
        String str = pmc.a;
        return d07Var.h(j, z7aVar);
    }

    @Override
    public final void k() {
        d07 d07Var = this.e;
        if (d07Var != null) {
            d07Var.k();
            return;
        }
        bi0 bi0Var = this.d;
        if (bi0Var != null) {
            bi0Var.k();
        }
    }

    @Override
    public final long m(long j) {
        d07 d07Var = this.e;
        String str = pmc.a;
        return d07Var.m(j);
    }

    @Override
    public final void n(long j) {
        d07 d07Var = this.e;
        String str = pmc.a;
        d07Var.n(j);
    }

    @Override
    public final long p() {
        d07 d07Var = this.e;
        String str = pmc.a;
        return d07Var.p();
    }

    @Override
    public final void q(c07 c07Var, long j) {
        this.f = c07Var;
        d07 d07Var = this.e;
        if (d07Var != null) {
            long j2 = this.h;
            if (j2 == -9223372036854775807L) {
                j2 = this.b;
            }
            d07Var.q(this, j2);
        }
    }

    @Override
    public final ccc s() {
        d07 d07Var = this.e;
        String str = pmc.a;
        return d07Var.s();
    }

    @Override
    public final boolean u(qh6 qh6Var) {
        d07 d07Var = this.e;
        if (d07Var != null && d07Var.u(qh6Var)) {
            return true;
        }
        return false;
    }

    @Override
    public final long v() {
        d07 d07Var = this.e;
        String str = pmc.a;
        return d07Var.v();
    }

    @Override
    public final void w(long j) {
        d07 d07Var = this.e;
        String str = pmc.a;
        d07Var.w(j);
    }
}

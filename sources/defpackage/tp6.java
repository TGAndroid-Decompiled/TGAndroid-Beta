package defpackage;
public final class tp6 implements gy6, fy6 {
    public final d47 a;
    public final long b;
    public final z17 c;
    public qh0 d;
    public gy6 e;
    public fy6 f;
    public long h = -9223372036854775807L;
    public boolean n;

    public tp6(d47 d47Var, z17 z17Var, long j) {
        this.a = d47Var;
        this.c = z17Var;
        this.b = j;
    }

    @Override
    public final void a(gy6 gy6Var) {
        fy6 fy6Var = this.f;
        String str = wjc.a;
        fy6Var.a(this);
    }

    public final void b(d47 d47Var) {
        long j = this.h;
        if (j == -9223372036854775807L) {
            j = this.b;
        }
        qh0 qh0Var = this.d;
        qh0Var.getClass();
        gy6 c = qh0Var.c(d47Var, this.c, j);
        this.e = c;
        if (this.n) {
            c.d();
        }
        if (this.f != null) {
            this.e.o(this, j);
        }
    }

    @Override
    public final long c(f94[] f94VarArr, boolean[] zArr, rz9[] rz9VarArr, boolean[] zArr2, long j) {
        long j2 = this.h;
        if (j2 != -9223372036854775807L && j == this.b) {
            j = j2;
        }
        this.h = -9223372036854775807L;
        gy6 gy6Var = this.e;
        String str = wjc.a;
        return gy6Var.c(f94VarArr, zArr, rz9VarArr, zArr2, j);
    }

    @Override
    public final void d() {
        this.n = true;
        gy6 gy6Var = this.e;
        if (gy6Var != null) {
            gy6Var.d();
        }
    }

    @Override
    public final long e() {
        gy6 gy6Var = this.e;
        String str = wjc.a;
        return gy6Var.e();
    }

    @Override
    public final boolean f() {
        gy6 gy6Var = this.e;
        if (gy6Var != null && gy6Var.f()) {
            return true;
        }
        return false;
    }

    @Override
    public final void g(cfa cfaVar) {
        gy6 gy6Var = (gy6) cfaVar;
        fy6 fy6Var = this.f;
        String str = wjc.a;
        fy6Var.g(this);
    }

    @Override
    public final long h(long j, t5a t5aVar) {
        gy6 gy6Var = this.e;
        String str = wjc.a;
        return gy6Var.h(j, t5aVar);
    }

    @Override
    public final void j() {
        gy6 gy6Var = this.e;
        if (gy6Var != null) {
            gy6Var.j();
            return;
        }
        qh0 qh0Var = this.d;
        if (qh0Var != null) {
            qh0Var.k();
        }
    }

    @Override
    public final long k(long j) {
        gy6 gy6Var = this.e;
        String str = wjc.a;
        return gy6Var.k(j);
    }

    @Override
    public final void l(long j) {
        gy6 gy6Var = this.e;
        String str = wjc.a;
        gy6Var.l(j);
    }

    @Override
    public final long n() {
        gy6 gy6Var = this.e;
        String str = wjc.a;
        return gy6Var.n();
    }

    @Override
    public final void o(fy6 fy6Var, long j) {
        this.f = fy6Var;
        gy6 gy6Var = this.e;
        if (gy6Var != null) {
            long j2 = this.h;
            if (j2 == -9223372036854775807L) {
                j2 = this.b;
            }
            gy6Var.o(this, j2);
        }
    }

    @Override
    public final g9c q() {
        gy6 gy6Var = this.e;
        String str = wjc.a;
        return gy6Var.q();
    }

    @Override
    public final boolean r(if6 if6Var) {
        gy6 gy6Var = this.e;
        if (gy6Var != null && gy6Var.r(if6Var)) {
            return true;
        }
        return false;
    }

    @Override
    public final long s() {
        gy6 gy6Var = this.e;
        String str = wjc.a;
        return gy6Var.s();
    }

    @Override
    public final void t(long j) {
        gy6 gy6Var = this.e;
        String str = wjc.a;
        gy6Var.t(j);
    }
}

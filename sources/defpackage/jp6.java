package defpackage;
public final class jp6 implements vx6, ux6 {
    public final t37 a;
    public final long b;
    public final p17 c;
    public qh0 d;
    public vx6 e;
    public ux6 f;
    public long h = -9223372036854775807L;
    public boolean n;

    public jp6(t37 t37Var, p17 p17Var, long j) {
        this.a = t37Var;
        this.c = p17Var;
        this.b = j;
    }

    @Override
    public final void a(vx6 vx6Var) {
        ux6 ux6Var = this.f;
        String str = hic.a;
        ux6Var.a(this);
    }

    public final void b(t37 t37Var) {
        long j = this.h;
        if (j == -9223372036854775807L) {
            j = this.b;
        }
        qh0 qh0Var = this.d;
        qh0Var.getClass();
        vx6 c = qh0Var.c(t37Var, this.c, j);
        this.e = c;
        if (this.n) {
            c.d();
        }
        if (this.f != null) {
            this.e.o(this, j);
        }
    }

    @Override
    public final long c(g94[] g94VarArr, boolean[] zArr, ky9[] ky9VarArr, boolean[] zArr2, long j) {
        long j2 = this.h;
        if (j2 != -9223372036854775807L && j == this.b) {
            j = j2;
        }
        this.h = -9223372036854775807L;
        vx6 vx6Var = this.e;
        String str = hic.a;
        return vx6Var.c(g94VarArr, zArr, ky9VarArr, zArr2, j);
    }

    @Override
    public final void d() {
        this.n = true;
        vx6 vx6Var = this.e;
        if (vx6Var != null) {
            vx6Var.d();
        }
    }

    @Override
    public final long e() {
        vx6 vx6Var = this.e;
        String str = hic.a;
        return vx6Var.e();
    }

    @Override
    public final boolean f() {
        vx6 vx6Var = this.e;
        if (vx6Var != null && vx6Var.f()) {
            return true;
        }
        return false;
    }

    @Override
    public final long h(long j, l4a l4aVar) {
        vx6 vx6Var = this.e;
        String str = hic.a;
        return vx6Var.h(j, l4aVar);
    }

    @Override
    public final void j() {
        vx6 vx6Var = this.e;
        if (vx6Var != null) {
            vx6Var.j();
            return;
        }
        qh0 qh0Var = this.d;
        if (qh0Var != null) {
            qh0Var.k();
        }
    }

    @Override
    public final long k(long j) {
        vx6 vx6Var = this.e;
        String str = hic.a;
        return vx6Var.k(j);
    }

    @Override
    public final void l(long j) {
        vx6 vx6Var = this.e;
        String str = hic.a;
        vx6Var.l(j);
    }

    @Override
    public final long n() {
        vx6 vx6Var = this.e;
        String str = hic.a;
        return vx6Var.n();
    }

    @Override
    public final void o(ux6 ux6Var, long j) {
        this.f = ux6Var;
        vx6 vx6Var = this.e;
        if (vx6Var != null) {
            long j2 = this.h;
            if (j2 == -9223372036854775807L) {
                j2 = this.b;
            }
            vx6Var.o(this, j2);
        }
    }

    @Override
    public final s7c q() {
        vx6 vx6Var = this.e;
        String str = hic.a;
        return vx6Var.q();
    }

    @Override
    public final boolean r(ye6 ye6Var) {
        vx6 vx6Var = this.e;
        if (vx6Var != null && vx6Var.r(ye6Var)) {
            return true;
        }
        return false;
    }

    @Override
    public final long s() {
        vx6 vx6Var = this.e;
        String str = hic.a;
        return vx6Var.s();
    }

    @Override
    public final void t(vda vdaVar) {
        vx6 vx6Var = (vx6) vdaVar;
        ux6 ux6Var = this.f;
        String str = hic.a;
        ux6Var.t(this);
    }

    @Override
    public final void u(long j) {
        vx6 vx6Var = this.e;
        String str = hic.a;
        vx6Var.u(j);
    }
}

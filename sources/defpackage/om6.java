package defpackage;
public final class om6 implements bv6, av6 {
    public final z07 a;
    public final long b;
    public final vy6 c;
    public rg0 d;
    public bv6 e;
    public av6 f;
    public long h = -9223372036854775807L;
    public boolean n;

    public om6(z07 z07Var, vy6 vy6Var, long j) {
        this.a = z07Var;
        this.c = vy6Var;
        this.b = j;
    }

    @Override
    public final void a(bv6 bv6Var) {
        av6 av6Var = this.f;
        String str = xec.a;
        av6Var.a(this);
    }

    public final void b(z07 z07Var) {
        long j = this.h;
        if (j == -9223372036854775807L) {
            j = this.b;
        }
        rg0 rg0Var = this.d;
        rg0Var.getClass();
        bv6 c = rg0Var.c(z07Var, this.c, j);
        this.e = c;
        if (this.n) {
            c.d();
        }
        if (this.f != null) {
            this.e.q(this, j);
        }
    }

    @Override
    public final long c(n74[] n74VarArr, boolean[] zArr, jv9[] jv9VarArr, boolean[] zArr2, long j) {
        long j2 = this.h;
        if (j2 != -9223372036854775807L && j == this.b) {
            j = j2;
        }
        this.h = -9223372036854775807L;
        bv6 bv6Var = this.e;
        String str = xec.a;
        return bv6Var.c(n74VarArr, zArr, jv9VarArr, zArr2, j);
    }

    @Override
    public final void d() {
        this.n = true;
        bv6 bv6Var = this.e;
        if (bv6Var != null) {
            bv6Var.d();
        }
    }

    @Override
    public final boolean e() {
        bv6 bv6Var = this.e;
        if (bv6Var != null && bv6Var.e()) {
            return true;
        }
        return false;
    }

    @Override
    public final void f(vaa vaaVar) {
        bv6 bv6Var = (bv6) vaaVar;
        av6 av6Var = this.f;
        String str = xec.a;
        av6Var.f(this);
    }

    @Override
    public final long h() {
        bv6 bv6Var = this.e;
        String str = xec.a;
        return bv6Var.h();
    }

    @Override
    public final long j(long j, l1a l1aVar) {
        bv6 bv6Var = this.e;
        String str = xec.a;
        return bv6Var.j(j, l1aVar);
    }

    @Override
    public final void l() {
        bv6 bv6Var = this.e;
        if (bv6Var != null) {
            bv6Var.l();
            return;
        }
        rg0 rg0Var = this.d;
        if (rg0Var != null) {
            rg0Var.k();
        }
    }

    @Override
    public final long m(long j) {
        bv6 bv6Var = this.e;
        String str = xec.a;
        return bv6Var.m(j);
    }

    @Override
    public final void n(long j) {
        bv6 bv6Var = this.e;
        String str = xec.a;
        bv6Var.n(j);
    }

    @Override
    public final long p() {
        bv6 bv6Var = this.e;
        String str = xec.a;
        return bv6Var.p();
    }

    @Override
    public final void q(av6 av6Var, long j) {
        this.f = av6Var;
        bv6 bv6Var = this.e;
        if (bv6Var != null) {
            long j2 = this.h;
            if (j2 == -9223372036854775807L) {
                j2 = this.b;
            }
            bv6Var.q(this, j2);
        }
    }

    @Override
    public final l4c r() {
        bv6 bv6Var = this.e;
        String str = xec.a;
        return bv6Var.r();
    }

    @Override
    public final boolean s(bc6 bc6Var) {
        bv6 bv6Var = this.e;
        if (bv6Var != null && bv6Var.s(bc6Var)) {
            return true;
        }
        return false;
    }

    @Override
    public final long t() {
        bv6 bv6Var = this.e;
        String str = xec.a;
        return bv6Var.t();
    }

    @Override
    public final void u(long j) {
        bv6 bv6Var = this.e;
        String str = xec.a;
        bv6Var.u(j);
    }
}

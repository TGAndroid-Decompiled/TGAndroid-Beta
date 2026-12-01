package defpackage;
public final class oo6 implements bx6, ax6 {
    public final y27 a;
    public final long b;
    public final u07 c;
    public ch0 d;
    public bx6 e;
    public ax6 f;
    public long h = -9223372036854775807L;
    public boolean n;

    public oo6(y27 y27Var, u07 u07Var, long j) {
        this.a = y27Var;
        this.c = u07Var;
        this.b = j;
    }

    @Override
    public final void a(bx6 bx6Var) {
        ax6 ax6Var = this.f;
        String str = mhc.a;
        ax6Var.a(this);
    }

    public final void b(y27 y27Var) {
        long j = this.h;
        if (j == -9223372036854775807L) {
            j = this.b;
        }
        ch0 ch0Var = this.d;
        ch0Var.getClass();
        bx6 c = ch0Var.c(y27Var, this.c, j);
        this.e = c;
        if (this.n) {
            c.d();
        }
        if (this.f != null) {
            this.e.o(this, j);
        }
    }

    @Override
    public final long c(k84[] k84VarArr, boolean[] zArr, ux9[] ux9VarArr, boolean[] zArr2, long j) {
        long j2 = this.h;
        if (j2 != -9223372036854775807L && j == this.b) {
            j = j2;
        }
        this.h = -9223372036854775807L;
        bx6 bx6Var = this.e;
        String str = mhc.a;
        return bx6Var.c(k84VarArr, zArr, ux9VarArr, zArr2, j);
    }

    @Override
    public final void d() {
        this.n = true;
        bx6 bx6Var = this.e;
        if (bx6Var != null) {
            bx6Var.d();
        }
    }

    @Override
    public final long e() {
        bx6 bx6Var = this.e;
        String str = mhc.a;
        return bx6Var.e();
    }

    @Override
    public final boolean f() {
        bx6 bx6Var = this.e;
        if (bx6Var != null && bx6Var.f()) {
            return true;
        }
        return false;
    }

    @Override
    public final long h(long j, v3a v3aVar) {
        bx6 bx6Var = this.e;
        String str = mhc.a;
        return bx6Var.h(j, v3aVar);
    }

    @Override
    public final void j() {
        bx6 bx6Var = this.e;
        if (bx6Var != null) {
            bx6Var.j();
            return;
        }
        ch0 ch0Var = this.d;
        if (ch0Var != null) {
            ch0Var.k();
        }
    }

    @Override
    public final long k(long j) {
        bx6 bx6Var = this.e;
        String str = mhc.a;
        return bx6Var.k(j);
    }

    @Override
    public final void l(long j) {
        bx6 bx6Var = this.e;
        String str = mhc.a;
        bx6Var.l(j);
    }

    @Override
    public final long n() {
        bx6 bx6Var = this.e;
        String str = mhc.a;
        return bx6Var.n();
    }

    @Override
    public final void o(ax6 ax6Var, long j) {
        this.f = ax6Var;
        bx6 bx6Var = this.e;
        if (bx6Var != null) {
            long j2 = this.h;
            if (j2 == -9223372036854775807L) {
                j2 = this.b;
            }
            bx6Var.o(this, j2);
        }
    }

    @Override
    public final z6c q() {
        bx6 bx6Var = this.e;
        String str = mhc.a;
        return bx6Var.q();
    }

    @Override
    public final boolean r(ce6 ce6Var) {
        bx6 bx6Var = this.e;
        if (bx6Var != null && bx6Var.r(ce6Var)) {
            return true;
        }
        return false;
    }

    @Override
    public final long s() {
        bx6 bx6Var = this.e;
        String str = mhc.a;
        return bx6Var.s();
    }

    @Override
    public final void t(long j) {
        bx6 bx6Var = this.e;
        String str = mhc.a;
        bx6Var.t(j);
    }

    @Override
    public final void z(gda gdaVar) {
        bx6 bx6Var = (bx6) gdaVar;
        ax6 ax6Var = this.f;
        String str = mhc.a;
        ax6Var.z(this);
    }
}

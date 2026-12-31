package defpackage;
public final class pp6 implements px6, ox6 {
    public final k37 a;
    public final long b;
    public final oh2 c;
    public li0 d;
    public px6 e;
    public ox6 f;
    public long h = -9223372036854775807L;
    public boolean n;

    public pp6(k37 k37Var, oh2 oh2Var, long j) {
        this.a = k37Var;
        this.c = oh2Var;
        this.b = j;
    }

    public final void a(k37 k37Var) {
        long j = this.h;
        if (j == -9223372036854775807L) {
            j = this.b;
        }
        li0 li0Var = this.d;
        li0Var.getClass();
        px6 c = li0Var.c(k37Var, this.c, j);
        this.e = c;
        if (this.n) {
            c.g();
        }
        if (this.f != null) {
            this.e.q(this, j);
        }
    }

    @Override
    public final long b(long j) {
        px6 px6Var = this.e;
        if (px6Var != null) {
            return px6Var.b(j);
        }
        return Long.MIN_VALUE;
    }

    @Override
    public final boolean d() {
        px6 px6Var = this.e;
        if (px6Var != null && px6Var.d()) {
            return true;
        }
        return false;
    }

    @Override
    public final long f(r84[] r84VarArr, boolean[] zArr, ax9[] ax9VarArr, boolean[] zArr2, long j) {
        long j2 = this.h;
        if (j2 != -9223372036854775807L && j == this.b) {
            j = j2;
        }
        this.h = -9223372036854775807L;
        px6 px6Var = this.e;
        String str = pjf.a;
        return px6Var.f(r84VarArr, zArr, ax9VarArr, zArr2, j);
    }

    @Override
    public final void g() {
        this.n = true;
        px6 px6Var = this.e;
        if (px6Var != null) {
            px6Var.g();
        }
    }

    @Override
    public final long h() {
        px6 px6Var = this.e;
        String str = pjf.a;
        return px6Var.h();
    }

    @Override
    public final long i(long j, b3a b3aVar) {
        px6 px6Var = this.e;
        String str = pjf.a;
        return px6Var.i(j, b3aVar);
    }

    @Override
    public final void k() {
        px6 px6Var = this.e;
        if (px6Var != null) {
            px6Var.k();
            return;
        }
        li0 li0Var = this.d;
        if (li0Var != null) {
            li0Var.k();
        }
    }

    @Override
    public final long l(long j) {
        px6 px6Var = this.e;
        String str = pjf.a;
        return px6Var.l(j);
    }

    @Override
    public final void m(long j) {
        px6 px6Var = this.e;
        String str = pjf.a;
        px6Var.m(j);
    }

    @Override
    public final long o() {
        px6 px6Var = this.e;
        String str = pjf.a;
        return px6Var.o();
    }

    @Override
    public final void p(px6 px6Var) {
        ox6 ox6Var = this.f;
        String str = pjf.a;
        ox6Var.p(this);
    }

    @Override
    public final void q(ox6 ox6Var, long j) {
        this.f = ox6Var;
        px6 px6Var = this.e;
        if (px6Var != null) {
            long j2 = this.h;
            if (j2 == -9223372036854775807L) {
                j2 = this.b;
            }
            px6Var.q(this, j2);
        }
    }

    @Override
    public final void r(bca bcaVar) {
        px6 px6Var = (px6) bcaVar;
        ox6 ox6Var = this.f;
        String str = pjf.a;
        ox6Var.r(this);
    }

    @Override
    public final j8f s() {
        px6 px6Var = this.e;
        String str = pjf.a;
        return px6Var.s();
    }

    @Override
    public final boolean u(ie6 ie6Var) {
        px6 px6Var = this.e;
        if (px6Var != null && px6Var.u(ie6Var)) {
            return true;
        }
        return false;
    }

    @Override
    public final long v() {
        px6 px6Var = this.e;
        String str = pjf.a;
        return px6Var.v();
    }

    @Override
    public final void w(long j) {
        px6 px6Var = this.e;
        String str = pjf.a;
        px6Var.w(j);
    }
}

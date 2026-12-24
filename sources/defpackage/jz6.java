package defpackage;
public final class jz6 implements j77, i77 {
    public final fd7 a;
    public final long b;
    public final b73 c;
    public nj0 d;
    public j77 e;
    public i77 f;
    public long h = -9223372036854775807L;
    public boolean n;

    public jz6(fd7 fd7Var, b73 b73Var, long j) {
        this.a = fd7Var;
        this.c = b73Var;
        this.b = j;
    }

    @Override
    public final void R(zqa zqaVar) {
        j77 j77Var = (j77) zqaVar;
        i77 i77Var = this.f;
        String str = ayc.a;
        i77Var.R(this);
    }

    public final void a(fd7 fd7Var) {
        long j = this.h;
        if (j == -9223372036854775807L) {
            j = this.b;
        }
        nj0 nj0Var = this.d;
        nj0Var.getClass();
        j77 c = nj0Var.c(fd7Var, this.c, j);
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
        j77 j77Var = this.e;
        if (j77Var != null) {
            return j77Var.b(j);
        }
        return Long.MIN_VALUE;
    }

    @Override
    public final long d(ne4[] ne4VarArr, boolean[] zArr, cba[] cbaVarArr, boolean[] zArr2, long j) {
        long j2 = this.h;
        if (j2 != -9223372036854775807L && j == this.b) {
            j = j2;
        }
        this.h = -9223372036854775807L;
        j77 j77Var = this.e;
        String str = ayc.a;
        return j77Var.d(ne4VarArr, zArr, cbaVarArr, zArr2, j);
    }

    @Override
    public final void e() {
        this.n = true;
        j77 j77Var = this.e;
        if (j77Var != null) {
            j77Var.e();
        }
    }

    @Override
    public final boolean f() {
        j77 j77Var = this.e;
        if (j77Var != null && j77Var.f()) {
            return true;
        }
        return false;
    }

    @Override
    public final long h() {
        j77 j77Var = this.e;
        String str = ayc.a;
        return j77Var.h();
    }

    @Override
    public final long i(long j, jha jhaVar) {
        j77 j77Var = this.e;
        String str = ayc.a;
        return j77Var.i(j, jhaVar);
    }

    @Override
    public final void k() {
        j77 j77Var = this.e;
        if (j77Var != null) {
            j77Var.k();
            return;
        }
        nj0 nj0Var = this.d;
        if (nj0Var != null) {
            nj0Var.k();
        }
    }

    @Override
    public final long m(long j) {
        j77 j77Var = this.e;
        String str = ayc.a;
        return j77Var.m(j);
    }

    @Override
    public final void n(long j) {
        j77 j77Var = this.e;
        String str = ayc.a;
        j77Var.n(j);
    }

    @Override
    public final long p() {
        j77 j77Var = this.e;
        String str = ayc.a;
        return j77Var.p();
    }

    @Override
    public final void q(i77 i77Var, long j) {
        this.f = i77Var;
        j77 j77Var = this.e;
        if (j77Var != null) {
            long j2 = this.h;
            if (j2 == -9223372036854775807L) {
                j2 = this.b;
            }
            j77Var.q(this, j2);
        }
    }

    @Override
    public final void r(j77 j77Var) {
        i77 i77Var = this.f;
        String str = ayc.a;
        i77Var.r(this);
    }

    @Override
    public final smc s() {
        j77 j77Var = this.e;
        String str = ayc.a;
        return j77Var.s();
    }

    @Override
    public final boolean t(fo6 fo6Var) {
        j77 j77Var = this.e;
        if (j77Var != null && j77Var.t(fo6Var)) {
            return true;
        }
        return false;
    }

    @Override
    public final long v() {
        j77 j77Var = this.e;
        String str = ayc.a;
        return j77Var.v();
    }

    @Override
    public final void w(long j) {
        j77 j77Var = this.e;
        String str = ayc.a;
        j77Var.w(j);
    }
}

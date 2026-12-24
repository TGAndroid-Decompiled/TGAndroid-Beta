package defpackage;
public final class ht6 implements h17, g17 {
    public final f77 a;
    public final long b;
    public final ue3 c;
    public bi0 d;
    public h17 e;
    public g17 f;
    public long h = -9223372036854775807L;
    public boolean n;

    public ht6(f77 f77Var, ue3 ue3Var, long j) {
        this.a = f77Var;
        this.c = ue3Var;
        this.b = j;
    }

    @Override
    public final void a(h17 h17Var) {
        g17 g17Var = this.f;
        String str = spc.a;
        g17Var.a(this);
    }

    public final void b(f77 f77Var) {
        long j = this.h;
        if (j == -9223372036854775807L) {
            j = this.b;
        }
        bi0 bi0Var = this.d;
        bi0Var.getClass();
        h17 c = bi0Var.c(f77Var, this.c, j);
        this.e = c;
        if (this.n) {
            c.e();
        }
        if (this.f != null) {
            this.e.q(this, j);
        }
    }

    @Override
    public final long c(aa4[] aa4VarArr, boolean[] zArr, t3a[] t3aVarArr, boolean[] zArr2, long j) {
        long j2 = this.h;
        if (j2 != -9223372036854775807L && j == this.b) {
            j = j2;
        }
        this.h = -9223372036854775807L;
        h17 h17Var = this.e;
        String str = spc.a;
        return h17Var.c(aa4VarArr, zArr, t3aVarArr, zArr2, j);
    }

    @Override
    public final void e() {
        this.n = true;
        h17 h17Var = this.e;
        if (h17Var != null) {
            h17Var.e();
        }
    }

    @Override
    public final void f(hja hjaVar) {
        h17 h17Var = (h17) hjaVar;
        g17 g17Var = this.f;
        String str = spc.a;
        g17Var.f(this);
    }

    @Override
    public final boolean g() {
        h17 h17Var = this.e;
        if (h17Var != null && h17Var.g()) {
            return true;
        }
        return false;
    }

    @Override
    public final long h() {
        h17 h17Var = this.e;
        String str = spc.a;
        return h17Var.h();
    }

    @Override
    public final long i(long j, w9a w9aVar) {
        h17 h17Var = this.e;
        String str = spc.a;
        return h17Var.i(j, w9aVar);
    }

    @Override
    public final void k() {
        h17 h17Var = this.e;
        if (h17Var != null) {
            h17Var.k();
            return;
        }
        bi0 bi0Var = this.d;
        if (bi0Var != null) {
            bi0Var.k();
        }
    }

    @Override
    public final long l(long j) {
        h17 h17Var = this.e;
        String str = spc.a;
        return h17Var.l(j);
    }

    @Override
    public final void n(long j) {
        h17 h17Var = this.e;
        String str = spc.a;
        h17Var.n(j);
    }

    @Override
    public final long p() {
        h17 h17Var = this.e;
        String str = spc.a;
        return h17Var.p();
    }

    @Override
    public final void q(g17 g17Var, long j) {
        this.f = g17Var;
        h17 h17Var = this.e;
        if (h17Var != null) {
            long j2 = this.h;
            if (j2 == -9223372036854775807L) {
                j2 = this.b;
            }
            h17Var.q(this, j2);
        }
    }

    @Override
    public final tec s() {
        h17 h17Var = this.e;
        String str = spc.a;
        return h17Var.s();
    }

    @Override
    public final boolean t(ei6 ei6Var) {
        h17 h17Var = this.e;
        if (h17Var != null && h17Var.t(ei6Var)) {
            return true;
        }
        return false;
    }

    @Override
    public final long v() {
        h17 h17Var = this.e;
        String str = spc.a;
        return h17Var.v();
    }

    @Override
    public final void w(long j) {
        h17 h17Var = this.e;
        String str = spc.a;
        h17Var.w(j);
    }
}

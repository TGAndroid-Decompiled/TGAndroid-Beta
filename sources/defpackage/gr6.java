package defpackage;
public final class gr6 implements qz6, pz6 {
    public final n57 a;
    public final long b;
    public final j37 c;
    public ai0 d;
    public qz6 e;
    public pz6 f;
    public long h = -9223372036854775807L;
    public boolean n;

    public gr6(n57 n57Var, j37 j37Var, long j) {
        this.a = n57Var;
        this.c = j37Var;
        this.b = j;
    }

    @Override
    public final void a(qz6 qz6Var) {
        pz6 pz6Var = this.f;
        String str = wkc.a;
        pz6Var.a(this);
    }

    public final void b(n57 n57Var) {
        long j = this.h;
        if (j == -9223372036854775807L) {
            j = this.b;
        }
        ai0 ai0Var = this.d;
        ai0Var.getClass();
        qz6 c = ai0Var.c(n57Var, this.c, j);
        this.e = c;
        if (this.n) {
            c.d();
        }
        if (this.f != null) {
            this.e.q(this, j);
        }
    }

    @Override
    public final long c(n94[] n94VarArr, boolean[] zArr, x0a[] x0aVarArr, boolean[] zArr2, long j) {
        long j2 = this.h;
        if (j2 != -9223372036854775807L && j == this.b) {
            j = j2;
        }
        this.h = -9223372036854775807L;
        qz6 qz6Var = this.e;
        String str = wkc.a;
        return qz6Var.c(n94VarArr, zArr, x0aVarArr, zArr2, j);
    }

    @Override
    public final void d() {
        this.n = true;
        qz6 qz6Var = this.e;
        if (qz6Var != null) {
            qz6Var.d();
        }
    }

    @Override
    public final boolean e() {
        qz6 qz6Var = this.e;
        if (qz6Var != null && qz6Var.e()) {
            return true;
        }
        return false;
    }

    @Override
    public final long g() {
        qz6 qz6Var = this.e;
        String str = wkc.a;
        return qz6Var.g();
    }

    @Override
    public final long i(long j, x6a x6aVar) {
        qz6 qz6Var = this.e;
        String str = wkc.a;
        return qz6Var.i(j, x6aVar);
    }

    @Override
    public final void k() {
        qz6 qz6Var = this.e;
        if (qz6Var != null) {
            qz6Var.k();
            return;
        }
        ai0 ai0Var = this.d;
        if (ai0Var != null) {
            ai0Var.k();
        }
    }

    @Override
    public final long l(long j) {
        qz6 qz6Var = this.e;
        String str = wkc.a;
        return qz6Var.l(j);
    }

    @Override
    public final void m(long j) {
        qz6 qz6Var = this.e;
        String str = wkc.a;
        qz6Var.m(j);
    }

    @Override
    public final void o(iga igaVar) {
        qz6 qz6Var = (qz6) igaVar;
        pz6 pz6Var = this.f;
        String str = wkc.a;
        pz6Var.o(this);
    }

    @Override
    public final long p() {
        qz6 qz6Var = this.e;
        String str = wkc.a;
        return qz6Var.p();
    }

    @Override
    public final void q(pz6 pz6Var, long j) {
        this.f = pz6Var;
        qz6 qz6Var = this.e;
        if (qz6Var != null) {
            long j2 = this.h;
            if (j2 == -9223372036854775807L) {
                j2 = this.b;
            }
            qz6Var.q(this, j2);
        }
    }

    @Override
    public final gac r() {
        qz6 qz6Var = this.e;
        String str = wkc.a;
        return qz6Var.r();
    }

    @Override
    public final boolean s(sg6 sg6Var) {
        qz6 qz6Var = this.e;
        if (qz6Var != null && qz6Var.s(sg6Var)) {
            return true;
        }
        return false;
    }

    @Override
    public final long t() {
        qz6 qz6Var = this.e;
        String str = wkc.a;
        return qz6Var.t();
    }

    @Override
    public final void u(long j) {
        qz6 qz6Var = this.e;
        String str = wkc.a;
        qz6Var.u(j);
    }
}

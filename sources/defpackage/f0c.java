package defpackage;
public final class f0c implements qz6, pz6 {
    public final qz6 a;
    public final long b;
    public pz6 c;

    public f0c(qz6 qz6Var, long j) {
        this.a = qz6Var;
        this.b = j;
    }

    @Override
    public final void a(qz6 qz6Var) {
        pz6 pz6Var = this.c;
        pz6Var.getClass();
        pz6Var.a(this);
    }

    @Override
    public final long c(n94[] n94VarArr, boolean[] zArr, x0a[] x0aVarArr, boolean[] zArr2, long j) {
        x0a[] x0aVarArr2 = new x0a[x0aVarArr.length];
        int i = 0;
        while (true) {
            x0a x0aVar = null;
            if (i >= x0aVarArr.length) {
                break;
            }
            e0c e0cVar = (e0c) x0aVarArr[i];
            if (e0cVar != null) {
                x0aVar = e0cVar.a;
            }
            x0aVarArr2[i] = x0aVar;
            i++;
        }
        qz6 qz6Var = this.a;
        long j2 = this.b;
        long c = qz6Var.c(n94VarArr, zArr, x0aVarArr2, zArr2, j - j2);
        for (int i2 = 0; i2 < x0aVarArr.length; i2++) {
            x0a x0aVar2 = x0aVarArr2[i2];
            if (x0aVar2 == null) {
                x0aVarArr[i2] = null;
            } else {
                x0a x0aVar3 = x0aVarArr[i2];
                if (x0aVar3 == null || ((e0c) x0aVar3).a != x0aVar2) {
                    x0aVarArr[i2] = new e0c(x0aVar2, j2);
                }
            }
        }
        return c + j2;
    }

    @Override
    public final void d() {
        String str = wkc.a;
        this.a.d();
    }

    @Override
    public final boolean e() {
        return this.a.e();
    }

    @Override
    public final long g() {
        long g = this.a.g();
        if (g == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return g + this.b;
    }

    @Override
    public final long i(long j, x6a x6aVar) {
        long j2 = this.b;
        return this.a.i(j - j2, x6aVar) + j2;
    }

    @Override
    public final void k() {
        this.a.k();
    }

    @Override
    public final long l(long j) {
        long j2 = this.b;
        return this.a.l(j - j2) + j2;
    }

    @Override
    public final void m(long j) {
        this.a.m(j - this.b);
    }

    @Override
    public final void o(iga igaVar) {
        qz6 qz6Var = (qz6) igaVar;
        pz6 pz6Var = this.c;
        pz6Var.getClass();
        pz6Var.o(this);
    }

    @Override
    public final long p() {
        long p = this.a.p();
        if (p == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return p + this.b;
    }

    @Override
    public final void q(pz6 pz6Var, long j) {
        this.c = pz6Var;
        this.a.q(this, j - this.b);
    }

    @Override
    public final gac r() {
        return this.a.r();
    }

    @Override
    public final boolean s(sg6 sg6Var) {
        ?? obj = new Object();
        long j = sg6Var.a;
        obj.b = sg6Var.b;
        obj.c = sg6Var.c;
        obj.a = j - this.b;
        return this.a.s(new sg6(obj));
    }

    @Override
    public final long t() {
        long t = this.a.t();
        if (t == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return t + this.b;
    }

    @Override
    public final void u(long j) {
        this.a.u(j - this.b);
    }
}

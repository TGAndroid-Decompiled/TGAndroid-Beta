package defpackage;
public final class lzb implements ly6, ky6 {
    public final ly6 a;
    public final long b;
    public ky6 c;

    public lzb(ly6 ly6Var, long j) {
        this.a = ly6Var;
        this.b = j;
    }

    @Override
    public final void a(ly6 ly6Var) {
        ky6 ky6Var = this.c;
        ky6Var.getClass();
        ky6Var.a(this);
    }

    @Override
    public final long c(j94[] j94VarArr, boolean[] zArr, c0a[] c0aVarArr, boolean[] zArr2, long j) {
        c0a[] c0aVarArr2 = new c0a[c0aVarArr.length];
        int i = 0;
        while (true) {
            c0a c0aVar = null;
            if (i >= c0aVarArr.length) {
                break;
            }
            kzb kzbVar = (kzb) c0aVarArr[i];
            if (kzbVar != null) {
                c0aVar = kzbVar.a;
            }
            c0aVarArr2[i] = c0aVar;
            i++;
        }
        ly6 ly6Var = this.a;
        long j2 = this.b;
        long c = ly6Var.c(j94VarArr, zArr, c0aVarArr2, zArr2, j - j2);
        for (int i2 = 0; i2 < c0aVarArr.length; i2++) {
            c0a c0aVar2 = c0aVarArr2[i2];
            if (c0aVar2 == null) {
                c0aVarArr[i2] = null;
            } else {
                c0a c0aVar3 = c0aVarArr[i2];
                if (c0aVar3 == null || ((kzb) c0aVar3).a != c0aVar2) {
                    c0aVarArr[i2] = new kzb(c0aVar2, j2);
                }
            }
        }
        return c + j2;
    }

    @Override
    public final void d() {
        String str = dkc.a;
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
    public final long h(long j, d6a d6aVar) {
        long j2 = this.b;
        return this.a.h(j - j2, d6aVar) + j2;
    }

    @Override
    public final void j() {
        this.a.j();
    }

    @Override
    public final long k(long j) {
        long j2 = this.b;
        return this.a.k(j - j2) + j2;
    }

    @Override
    public final void l(long j) {
        this.a.l(j - this.b);
    }

    @Override
    public final long n() {
        long n = this.a.n();
        if (n == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return n + this.b;
    }

    @Override
    public final void o(ky6 ky6Var, long j) {
        this.c = ky6Var;
        this.a.o(this, j - this.b);
    }

    @Override
    public final m9c p() {
        return this.a.p();
    }

    @Override
    public final void q(nfa nfaVar) {
        ly6 ly6Var = (ly6) nfaVar;
        ky6 ky6Var = this.c;
        ky6Var.getClass();
        ky6Var.q(this);
    }

    @Override
    public final boolean r(nf6 nf6Var) {
        ?? obj = new Object();
        long j = nf6Var.a;
        obj.b = nf6Var.b;
        obj.c = nf6Var.c;
        obj.a = j - this.b;
        return this.a.r(new nf6(obj));
    }

    @Override
    public final long s() {
        long s = this.a.s();
        if (s == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return s + this.b;
    }

    @Override
    public final void t(long j) {
        this.a.t(j - this.b);
    }
}

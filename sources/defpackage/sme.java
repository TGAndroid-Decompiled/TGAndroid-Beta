package defpackage;
public final class sme implements f07, e07 {
    public final f07 a;
    public final long b;
    public e07 c;

    public sme(f07 f07Var, long j) {
        this.a = f07Var;
        this.b = j;
    }

    @Override
    public final long b(long j) {
        long j2;
        int i = (j > Long.MIN_VALUE ? 1 : (j == Long.MIN_VALUE ? 0 : -1));
        long j3 = this.b;
        if (i == 0) {
            j2 = Long.MIN_VALUE;
        } else {
            j2 = j - j3;
        }
        long b = this.a.b(j2);
        if (b == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return b + j3;
    }

    @Override
    public final void d(f07 f07Var) {
        e07 e07Var = this.c;
        e07Var.getClass();
        e07Var.d(this);
    }

    @Override
    public final boolean f() {
        return this.a.f();
    }

    @Override
    public final long g(ra4[] ra4VarArr, boolean[] zArr, f1a[] f1aVarArr, boolean[] zArr2, long j) {
        f1a[] f1aVarArr2 = new f1a[f1aVarArr.length];
        int i = 0;
        while (true) {
            f1a f1aVar = null;
            if (i >= f1aVarArr.length) {
                break;
            }
            rme rmeVar = (rme) f1aVarArr[i];
            if (rmeVar != null) {
                f1aVar = rmeVar.a;
            }
            f1aVarArr2[i] = f1aVar;
            i++;
        }
        f07 f07Var = this.a;
        long j2 = this.b;
        long g = f07Var.g(ra4VarArr, zArr, f1aVarArr2, zArr2, j - j2);
        for (int i2 = 0; i2 < f1aVarArr.length; i2++) {
            f1a f1aVar2 = f1aVarArr2[i2];
            if (f1aVar2 == null) {
                f1aVarArr[i2] = null;
            } else {
                f1a f1aVar3 = f1aVarArr[i2];
                if (f1aVar3 == null || ((rme) f1aVar3).a != f1aVar2) {
                    f1aVarArr[i2] = new rme(f1aVar2, j2);
                }
            }
        }
        return g + j2;
    }

    @Override
    public final void h() {
        String str = t7f.a;
        this.a.h();
    }

    @Override
    public final long j() {
        long j = this.a.j();
        if (j == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return j + this.b;
    }

    @Override
    public final long k(long j, g7a g7aVar) {
        long j2 = this.b;
        return this.a.k(j - j2, g7aVar) + j2;
    }

    @Override
    public final void l() {
        this.a.l();
    }

    @Override
    public final long m(long j) {
        long j2 = this.b;
        return this.a.m(j - j2) + j2;
    }

    @Override
    public final void n(long j) {
        this.a.n(j - this.b);
    }

    @Override
    public final void p(oga ogaVar) {
        f07 f07Var = (f07) ogaVar;
        e07 e07Var = this.c;
        e07Var.getClass();
        e07Var.p(this);
    }

    @Override
    public final long q() {
        long q = this.a.q();
        if (q == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return q + this.b;
    }

    @Override
    public final void r(e07 e07Var, long j) {
        this.c = e07Var;
        this.a.r(this, j - this.b);
    }

    @Override
    public final xwe s() {
        return this.a.s();
    }

    @Override
    public final boolean t(sh6 sh6Var) {
        ?? obj = new Object();
        long j = sh6Var.a;
        obj.b = sh6Var.b;
        obj.c = sh6Var.c;
        obj.a = j - this.b;
        return this.a.t(new sh6(obj));
    }

    @Override
    public final long u() {
        long u = this.a.u();
        if (u == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return u + this.b;
    }

    @Override
    public final void v(long j) {
        this.a.v(j - this.b);
    }
}

package defpackage;
public final class bbc implements u67, t67 {
    public final u67 a;
    public final long b;
    public t67 c;

    public bbc(u67 u67Var, long j) {
        this.a = u67Var;
        this.b = j;
    }

    @Override
    public final void R(zpa zpaVar) {
        u67 u67Var = (u67) zpaVar;
        t67 t67Var = this.c;
        t67Var.getClass();
        t67Var.R(this);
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
    public final long d(le4[] le4VarArr, boolean[] zArr, caa[] caaVarArr, boolean[] zArr2, long j) {
        caa[] caaVarArr2 = new caa[caaVarArr.length];
        int i = 0;
        while (true) {
            caa caaVar = null;
            if (i >= caaVarArr.length) {
                break;
            }
            abc abcVar = (abc) caaVarArr[i];
            if (abcVar != null) {
                caaVar = abcVar.a;
            }
            caaVarArr2[i] = caaVar;
            i++;
        }
        u67 u67Var = this.a;
        long j2 = this.b;
        long d = u67Var.d(le4VarArr, zArr, caaVarArr2, zArr2, j - j2);
        for (int i2 = 0; i2 < caaVarArr.length; i2++) {
            caa caaVar2 = caaVarArr2[i2];
            if (caaVar2 == null) {
                caaVarArr[i2] = null;
            } else {
                caa caaVar3 = caaVarArr[i2];
                if (caaVar3 == null || ((abc) caaVar3).a != caaVar2) {
                    caaVarArr[i2] = new abc(caaVar2, j2);
                }
            }
        }
        return d + j2;
    }

    @Override
    public final void e() {
        String str = swc.a;
        this.a.e();
    }

    @Override
    public final boolean f() {
        return this.a.f();
    }

    @Override
    public final long h() {
        long h = this.a.h();
        if (h == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return h + this.b;
    }

    @Override
    public final long i(long j, jga jgaVar) {
        long j2 = this.b;
        return this.a.i(j - j2, jgaVar) + j2;
    }

    @Override
    public final void k() {
        this.a.k();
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
    public final long p() {
        long p = this.a.p();
        if (p == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return p + this.b;
    }

    @Override
    public final void q(t67 t67Var, long j) {
        this.c = t67Var;
        this.a.q(this, j - this.b);
    }

    @Override
    public final void r(u67 u67Var) {
        t67 t67Var = this.c;
        t67Var.getClass();
        t67Var.r(this);
    }

    @Override
    public final ilc s() {
        return this.a.s();
    }

    @Override
    public final boolean t(co6 co6Var) {
        ?? obj = new Object();
        long j = co6Var.a;
        obj.b = co6Var.b;
        obj.c = co6Var.c;
        obj.a = j - this.b;
        return this.a.t(new co6(obj));
    }

    @Override
    public final long v() {
        long v = this.a.v();
        if (v == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return v + this.b;
    }

    @Override
    public final void w(long j) {
        this.a.w(j - this.b);
    }
}

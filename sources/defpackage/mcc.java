package defpackage;
public final class mcc implements j77, i77 {
    public final j77 a;
    public final long b;
    public i77 c;

    public mcc(j77 j77Var, long j) {
        this.a = j77Var;
        this.b = j;
    }

    @Override
    public final void R(zqa zqaVar) {
        j77 j77Var = (j77) zqaVar;
        i77 i77Var = this.c;
        i77Var.getClass();
        i77Var.R(this);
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
    public final long d(ne4[] ne4VarArr, boolean[] zArr, cba[] cbaVarArr, boolean[] zArr2, long j) {
        cba[] cbaVarArr2 = new cba[cbaVarArr.length];
        int i = 0;
        while (true) {
            cba cbaVar = null;
            if (i >= cbaVarArr.length) {
                break;
            }
            lcc lccVar = (lcc) cbaVarArr[i];
            if (lccVar != null) {
                cbaVar = lccVar.a;
            }
            cbaVarArr2[i] = cbaVar;
            i++;
        }
        j77 j77Var = this.a;
        long j2 = this.b;
        long d = j77Var.d(ne4VarArr, zArr, cbaVarArr2, zArr2, j - j2);
        for (int i2 = 0; i2 < cbaVarArr.length; i2++) {
            cba cbaVar2 = cbaVarArr2[i2];
            if (cbaVar2 == null) {
                cbaVarArr[i2] = null;
            } else {
                cba cbaVar3 = cbaVarArr[i2];
                if (cbaVar3 == null || ((lcc) cbaVar3).a != cbaVar2) {
                    cbaVarArr[i2] = new lcc(cbaVar2, j2);
                }
            }
        }
        return d + j2;
    }

    @Override
    public final void e() {
        String str = ayc.a;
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
    public final long i(long j, jha jhaVar) {
        long j2 = this.b;
        return this.a.i(j - j2, jhaVar) + j2;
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
    public final void q(i77 i77Var, long j) {
        this.c = i77Var;
        this.a.q(this, j - this.b);
    }

    @Override
    public final void r(j77 j77Var) {
        i77 i77Var = this.c;
        i77Var.getClass();
        i77Var.r(this);
    }

    @Override
    public final smc s() {
        return this.a.s();
    }

    @Override
    public final boolean t(fo6 fo6Var) {
        ?? obj = new Object();
        long j = fo6Var.a;
        obj.b = fo6Var.b;
        obj.c = fo6Var.c;
        obj.a = j - this.b;
        return this.a.t(new fo6(obj));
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

package defpackage;
public final class qvd implements c77, b77 {
    public final c77 a;
    public final long b;
    public b77 c;

    public qvd(c77 c77Var, long j) {
        this.a = c77Var;
        this.b = j;
    }

    @Override
    public final void b0(rqa rqaVar) {
        c77 c77Var = (c77) rqaVar;
        b77 b77Var = this.c;
        b77Var.getClass();
        b77Var.b0(this);
    }

    @Override
    public final long c(long j) {
        long j2;
        int i = (j > Long.MIN_VALUE ? 1 : (j == Long.MIN_VALUE ? 0 : -1));
        long j3 = this.b;
        if (i == 0) {
            j2 = Long.MIN_VALUE;
        } else {
            j2 = j - j3;
        }
        long c = this.a.c(j2);
        if (c == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return c + j3;
    }

    @Override
    public final long e(ge4[] ge4VarArr, boolean[] zArr, uaa[] uaaVarArr, boolean[] zArr2, long j) {
        uaa[] uaaVarArr2 = new uaa[uaaVarArr.length];
        int i = 0;
        while (true) {
            uaa uaaVar = null;
            if (i >= uaaVarArr.length) {
                break;
            }
            pvd pvdVar = (pvd) uaaVarArr[i];
            if (pvdVar != null) {
                uaaVar = pvdVar.a;
            }
            uaaVarArr2[i] = uaaVar;
            i++;
        }
        c77 c77Var = this.a;
        long j2 = this.b;
        long e = c77Var.e(ge4VarArr, zArr, uaaVarArr2, zArr2, j - j2);
        for (int i2 = 0; i2 < uaaVarArr.length; i2++) {
            uaa uaaVar2 = uaaVarArr2[i2];
            if (uaaVar2 == null) {
                uaaVarArr[i2] = null;
            } else {
                uaa uaaVar3 = uaaVarArr[i2];
                if (uaaVar3 == null || ((pvd) uaaVar3).a != uaaVar2) {
                    uaaVarArr[i2] = new pvd(uaaVar2, j2);
                }
            }
        }
        return e + j2;
    }

    @Override
    public final boolean f() {
        return this.a.f();
    }

    @Override
    public final void g() {
        String str = ghe.a;
        this.a.g();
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
    public final long i(long j, bha bhaVar) {
        long j2 = this.b;
        return this.a.i(j - j2, bhaVar) + j2;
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
    public final long o() {
        long o = this.a.o();
        if (o == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return o + this.b;
    }

    @Override
    public final void q(b77 b77Var, long j) {
        this.c = b77Var;
        this.a.q(this, j - this.b);
    }

    @Override
    public final w5e r() {
        return this.a.r();
    }

    @Override
    public final boolean s(yn6 yn6Var) {
        ?? obj = new Object();
        long j = yn6Var.a;
        obj.b = yn6Var.b;
        obj.c = yn6Var.c;
        obj.a = j - this.b;
        return this.a.s(new yn6(obj));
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
    public final void v(long j) {
        this.a.v(j - this.b);
    }

    @Override
    public final void w(c77 c77Var) {
        b77 b77Var = this.c;
        b77Var.getClass();
        b77Var.w(this);
    }
}

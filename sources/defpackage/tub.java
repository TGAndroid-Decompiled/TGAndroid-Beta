package defpackage;
public final class tub implements vv6, uv6 {
    public final vv6 a;
    public final long b;
    public uv6 c;

    public tub(vv6 vv6Var, long j) {
        this.a = vv6Var;
        this.b = j;
    }

    @Override
    public final void a(vv6 vv6Var) {
        uv6 uv6Var = this.c;
        uv6Var.getClass();
        uv6Var.a(this);
    }

    @Override
    public final long c(h84[] h84VarArr, boolean[] zArr, tv9[] tv9VarArr, boolean[] zArr2, long j) {
        tv9[] tv9VarArr2 = new tv9[tv9VarArr.length];
        int i = 0;
        while (true) {
            tv9 tv9Var = null;
            if (i >= tv9VarArr.length) {
                break;
            }
            sub subVar = (sub) tv9VarArr[i];
            if (subVar != null) {
                tv9Var = subVar.a;
            }
            tv9VarArr2[i] = tv9Var;
            i++;
        }
        vv6 vv6Var = this.a;
        long j2 = this.b;
        long c = vv6Var.c(h84VarArr, zArr, tv9VarArr2, zArr2, j - j2);
        for (int i2 = 0; i2 < tv9VarArr.length; i2++) {
            tv9 tv9Var2 = tv9VarArr2[i2];
            if (tv9Var2 == null) {
                tv9VarArr[i2] = null;
            } else {
                tv9 tv9Var3 = tv9VarArr[i2];
                if (tv9Var3 == null || ((sub) tv9Var3).a != tv9Var2) {
                    tv9VarArr[i2] = new sub(tv9Var2, j2);
                }
            }
        }
        return c + j2;
    }

    @Override
    public final void d() {
        String str = ifc.a;
        this.a.d();
    }

    @Override
    public final boolean e() {
        return this.a.e();
    }

    @Override
    public final long f() {
        long f = this.a.f();
        if (f == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return f + this.b;
    }

    @Override
    public final long h(long j, t1a t1aVar) {
        long j2 = this.b;
        return this.a.h(j - j2, t1aVar) + j2;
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
    public final void o(uv6 uv6Var, long j) {
        this.c = uv6Var;
        this.a.o(this, j - this.b);
    }

    @Override
    public final v4c q() {
        return this.a.q();
    }

    @Override
    public final void r(bba bbaVar) {
        vv6 vv6Var = (vv6) bbaVar;
        uv6 uv6Var = this.c;
        uv6Var.getClass();
        uv6Var.r(this);
    }

    @Override
    public final boolean s(wc6 wc6Var) {
        ?? obj = new Object();
        long j = wc6Var.a;
        obj.b = wc6Var.b;
        obj.c = wc6Var.c;
        obj.a = j - this.b;
        return this.a.s(new wc6(obj));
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

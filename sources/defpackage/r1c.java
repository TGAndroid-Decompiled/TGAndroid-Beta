package defpackage;
public final class r1c implements zz6, yz6 {
    public final zz6 a;
    public final long b;
    public yz6 c;

    public r1c(zz6 zz6Var, long j) {
        this.a = zz6Var;
        this.b = j;
    }

    @Override
    public final void a(zz6 zz6Var) {
        yz6 yz6Var = this.c;
        yz6Var.getClass();
        yz6Var.a(this);
    }

    @Override
    public final void c(fha fhaVar) {
        zz6 zz6Var = (zz6) fhaVar;
        yz6 yz6Var = this.c;
        yz6Var.getClass();
        yz6Var.c(this);
    }

    @Override
    public final boolean d() {
        return this.a.d();
    }

    @Override
    public final long e(aa4[] aa4VarArr, boolean[] zArr, u1a[] u1aVarArr, boolean[] zArr2, long j) {
        u1a[] u1aVarArr2 = new u1a[u1aVarArr.length];
        int i = 0;
        while (true) {
            u1a u1aVar = null;
            if (i >= u1aVarArr.length) {
                break;
            }
            q1c q1cVar = (q1c) u1aVarArr[i];
            if (q1cVar != null) {
                u1aVar = q1cVar.a;
            }
            u1aVarArr2[i] = u1aVar;
            i++;
        }
        zz6 zz6Var = this.a;
        long j2 = this.b;
        long e = zz6Var.e(aa4VarArr, zArr, u1aVarArr2, zArr2, j - j2);
        for (int i2 = 0; i2 < u1aVarArr.length; i2++) {
            u1a u1aVar2 = u1aVarArr2[i2];
            if (u1aVar2 == null) {
                u1aVarArr[i2] = null;
            } else {
                u1a u1aVar3 = u1aVarArr[i2];
                if (u1aVar3 == null || ((q1c) u1aVar3).a != u1aVar2) {
                    u1aVarArr[i2] = new q1c(u1aVar2, j2);
                }
            }
        }
        return e + j2;
    }

    @Override
    public final void f() {
        String str = gmc.a;
        this.a.f();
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
    public final long h(long j, v7a v7aVar) {
        long j2 = this.b;
        return this.a.h(j - j2, v7aVar) + j2;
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
    public final void q(yz6 yz6Var, long j) {
        this.c = yz6Var;
        this.a.q(this, j - this.b);
    }

    @Override
    public final tbc s() {
        return this.a.s();
    }

    @Override
    public final boolean u(nh6 nh6Var) {
        ?? obj = new Object();
        long j = nh6Var.a;
        obj.b = nh6Var.b;
        obj.c = nh6Var.c;
        obj.a = j - this.b;
        return this.a.u(new nh6(obj));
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

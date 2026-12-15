package defpackage;
public final class a2c implements d07, c07 {
    public final d07 a;
    public final long b;
    public c07 c;

    public a2c(d07 d07Var, long j) {
        this.a = d07Var;
        this.b = j;
    }

    @Override
    public final void a(d07 d07Var) {
        c07 c07Var = this.c;
        c07Var.getClass();
        c07Var.a(this);
    }

    @Override
    public final void c(jha jhaVar) {
        d07 d07Var = (d07) jhaVar;
        c07 c07Var = this.c;
        c07Var.getClass();
        c07Var.c(this);
    }

    @Override
    public final boolean d() {
        return this.a.d();
    }

    @Override
    public final long e(da4[] da4VarArr, boolean[] zArr, y1a[] y1aVarArr, boolean[] zArr2, long j) {
        y1a[] y1aVarArr2 = new y1a[y1aVarArr.length];
        int i = 0;
        while (true) {
            y1a y1aVar = null;
            if (i >= y1aVarArr.length) {
                break;
            }
            z1c z1cVar = (z1c) y1aVarArr[i];
            if (z1cVar != null) {
                y1aVar = z1cVar.a;
            }
            y1aVarArr2[i] = y1aVar;
            i++;
        }
        d07 d07Var = this.a;
        long j2 = this.b;
        long e = d07Var.e(da4VarArr, zArr, y1aVarArr2, zArr2, j - j2);
        for (int i2 = 0; i2 < y1aVarArr.length; i2++) {
            y1a y1aVar2 = y1aVarArr2[i2];
            if (y1aVar2 == null) {
                y1aVarArr[i2] = null;
            } else {
                y1a y1aVar3 = y1aVarArr[i2];
                if (y1aVar3 == null || ((z1c) y1aVar3).a != y1aVar2) {
                    y1aVarArr[i2] = new z1c(y1aVar2, j2);
                }
            }
        }
        return e + j2;
    }

    @Override
    public final void f() {
        String str = pmc.a;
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
    public final long h(long j, z7a z7aVar) {
        long j2 = this.b;
        return this.a.h(j - j2, z7aVar) + j2;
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
    public final void q(c07 c07Var, long j) {
        this.c = c07Var;
        this.a.q(this, j - this.b);
    }

    @Override
    public final ccc s() {
        return this.a.s();
    }

    @Override
    public final boolean u(qh6 qh6Var) {
        ?? obj = new Object();
        long j = qh6Var.a;
        obj.b = qh6Var.b;
        obj.c = qh6Var.c;
        obj.a = j - this.b;
        return this.a.u(new qh6(obj));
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

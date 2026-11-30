package defpackage;
public final class ovb implements ew6, dw6 {
    public final ew6 a;
    public final long b;
    public dw6 c;

    public ovb(ew6 ew6Var, long j) {
        this.a = ew6Var;
        this.b = j;
    }

    @Override
    public final void a(ew6 ew6Var) {
        dw6 dw6Var = this.c;
        dw6Var.getClass();
        dw6Var.a(this);
    }

    @Override
    public final long c(p74[] p74VarArr, boolean[] zArr, rw9[] rw9VarArr, boolean[] zArr2, long j) {
        rw9[] rw9VarArr2 = new rw9[rw9VarArr.length];
        int i = 0;
        while (true) {
            rw9 rw9Var = null;
            if (i >= rw9VarArr.length) {
                break;
            }
            nvb nvbVar = (nvb) rw9VarArr[i];
            if (nvbVar != null) {
                rw9Var = nvbVar.a;
            }
            rw9VarArr2[i] = rw9Var;
            i++;
        }
        ew6 ew6Var = this.a;
        long j2 = this.b;
        long c = ew6Var.c(p74VarArr, zArr, rw9VarArr2, zArr2, j - j2);
        for (int i2 = 0; i2 < rw9VarArr.length; i2++) {
            rw9 rw9Var2 = rw9VarArr2[i2];
            if (rw9Var2 == null) {
                rw9VarArr[i2] = null;
            } else {
                rw9 rw9Var3 = rw9VarArr[i2];
                if (rw9Var3 == null || ((nvb) rw9Var3).a != rw9Var2) {
                    rw9VarArr[i2] = new nvb(rw9Var2, j2);
                }
            }
        }
        return c + j2;
    }

    @Override
    public final void d() {
        String str = egc.a;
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
    public final void h(bca bcaVar) {
        ew6 ew6Var = (ew6) bcaVar;
        dw6 dw6Var = this.c;
        dw6Var.getClass();
        dw6Var.h(this);
    }

    @Override
    public final long i(long j, s2a s2aVar) {
        long j2 = this.b;
        return this.a.i(j - j2, s2aVar) + j2;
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
    public final void p(dw6 dw6Var, long j) {
        this.c = dw6Var;
        this.a.p(this, j - this.b);
    }

    @Override
    public final s5c q() {
        return this.a.q();
    }

    @Override
    public final boolean r(fd6 fd6Var) {
        ?? obj = new Object();
        long j = fd6Var.a;
        obj.b = fd6Var.b;
        obj.c = fd6Var.c;
        obj.a = j - this.b;
        return this.a.r(new fd6(obj));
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

package defpackage;
public final class oxb implements ux6, tx6 {
    public final ux6 a;
    public final long b;
    public tx6 c;

    public oxb(ux6 ux6Var, long j) {
        this.a = ux6Var;
        this.b = j;
    }

    @Override
    public final void a(ux6 ux6Var) {
        tx6 tx6Var = this.c;
        tx6Var.getClass();
        tx6Var.a(this);
    }

    @Override
    public final long c(f94[] f94VarArr, boolean[] zArr, ky9[] ky9VarArr, boolean[] zArr2, long j) {
        ky9[] ky9VarArr2 = new ky9[ky9VarArr.length];
        int i = 0;
        while (true) {
            ky9 ky9Var = null;
            if (i >= ky9VarArr.length) {
                break;
            }
            nxb nxbVar = (nxb) ky9VarArr[i];
            if (nxbVar != null) {
                ky9Var = nxbVar.a;
            }
            ky9VarArr2[i] = ky9Var;
            i++;
        }
        ux6 ux6Var = this.a;
        long j2 = this.b;
        long c = ux6Var.c(f94VarArr, zArr, ky9VarArr2, zArr2, j - j2);
        for (int i2 = 0; i2 < ky9VarArr.length; i2++) {
            ky9 ky9Var2 = ky9VarArr2[i2];
            if (ky9Var2 == null) {
                ky9VarArr[i2] = null;
            } else {
                ky9 ky9Var3 = ky9VarArr[i2];
                if (ky9Var3 == null || ((nxb) ky9Var3).a != ky9Var2) {
                    ky9VarArr[i2] = new nxb(ky9Var2, j2);
                }
            }
        }
        return c + j2;
    }

    @Override
    public final void d() {
        String str = hic.a;
        this.a.d();
    }

    @Override
    public final long e() {
        long e = this.a.e();
        if (e == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return e + this.b;
    }

    @Override
    public final boolean f() {
        return this.a.f();
    }

    @Override
    public final long h(long j, l4a l4aVar) {
        long j2 = this.b;
        return this.a.h(j - j2, l4aVar) + j2;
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
    public final void o(tx6 tx6Var, long j) {
        this.c = tx6Var;
        this.a.o(this, j - this.b);
    }

    @Override
    public final s7c q() {
        return this.a.q();
    }

    @Override
    public final boolean r(xe6 xe6Var) {
        ?? obj = new Object();
        long j = xe6Var.a;
        obj.b = xe6Var.b;
        obj.c = xe6Var.c;
        obj.a = j - this.b;
        return this.a.r(new xe6(obj));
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
    public final void t(vda vdaVar) {
        ux6 ux6Var = (ux6) vdaVar;
        tx6 tx6Var = this.c;
        tx6Var.getClass();
        tx6Var.t(this);
    }

    @Override
    public final void u(long j) {
        this.a.u(j - this.b);
    }
}

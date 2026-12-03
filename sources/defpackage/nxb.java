package defpackage;
public final class nxb implements vx6, ux6 {
    public final vx6 a;
    public final long b;
    public ux6 c;

    public nxb(vx6 vx6Var, long j) {
        this.a = vx6Var;
        this.b = j;
    }

    @Override
    public final void a(vx6 vx6Var) {
        ux6 ux6Var = this.c;
        ux6Var.getClass();
        ux6Var.a(this);
    }

    @Override
    public final long c(g94[] g94VarArr, boolean[] zArr, ky9[] ky9VarArr, boolean[] zArr2, long j) {
        ky9[] ky9VarArr2 = new ky9[ky9VarArr.length];
        int i = 0;
        while (true) {
            ky9 ky9Var = null;
            if (i >= ky9VarArr.length) {
                break;
            }
            mxb mxbVar = (mxb) ky9VarArr[i];
            if (mxbVar != null) {
                ky9Var = mxbVar.a;
            }
            ky9VarArr2[i] = ky9Var;
            i++;
        }
        vx6 vx6Var = this.a;
        long j2 = this.b;
        long c = vx6Var.c(g94VarArr, zArr, ky9VarArr2, zArr2, j - j2);
        for (int i2 = 0; i2 < ky9VarArr.length; i2++) {
            ky9 ky9Var2 = ky9VarArr2[i2];
            if (ky9Var2 == null) {
                ky9VarArr[i2] = null;
            } else {
                ky9 ky9Var3 = ky9VarArr[i2];
                if (ky9Var3 == null || ((mxb) ky9Var3).a != ky9Var2) {
                    ky9VarArr[i2] = new mxb(ky9Var2, j2);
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
    public final void o(ux6 ux6Var, long j) {
        this.c = ux6Var;
        this.a.o(this, j - this.b);
    }

    @Override
    public final s7c q() {
        return this.a.q();
    }

    @Override
    public final boolean r(ye6 ye6Var) {
        ?? obj = new Object();
        long j = ye6Var.a;
        obj.b = ye6Var.b;
        obj.c = ye6Var.c;
        obj.a = j - this.b;
        return this.a.r(new ye6(obj));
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
        vx6 vx6Var = (vx6) vdaVar;
        ux6 ux6Var = this.c;
        ux6Var.getClass();
        ux6Var.t(this);
    }

    @Override
    public final void u(long j) {
        this.a.u(j - this.b);
    }
}

package defpackage;
public final class qwb implements bx6, ax6 {
    public final bx6 a;
    public final long b;
    public ax6 c;

    public qwb(bx6 bx6Var, long j) {
        this.a = bx6Var;
        this.b = j;
    }

    @Override
    public final void a(bx6 bx6Var) {
        ax6 ax6Var = this.c;
        ax6Var.getClass();
        ax6Var.a(this);
    }

    @Override
    public final long c(k84[] k84VarArr, boolean[] zArr, qx9[] qx9VarArr, boolean[] zArr2, long j) {
        qx9[] qx9VarArr2 = new qx9[qx9VarArr.length];
        int i = 0;
        while (true) {
            qx9 qx9Var = null;
            if (i >= qx9VarArr.length) {
                break;
            }
            pwb pwbVar = (pwb) qx9VarArr[i];
            if (pwbVar != null) {
                qx9Var = pwbVar.a;
            }
            qx9VarArr2[i] = qx9Var;
            i++;
        }
        bx6 bx6Var = this.a;
        long j2 = this.b;
        long c = bx6Var.c(k84VarArr, zArr, qx9VarArr2, zArr2, j - j2);
        for (int i2 = 0; i2 < qx9VarArr.length; i2++) {
            qx9 qx9Var2 = qx9VarArr2[i2];
            if (qx9Var2 == null) {
                qx9VarArr[i2] = null;
            } else {
                qx9 qx9Var3 = qx9VarArr[i2];
                if (qx9Var3 == null || ((pwb) qx9Var3).a != qx9Var2) {
                    qx9VarArr[i2] = new pwb(qx9Var2, j2);
                }
            }
        }
        return c + j2;
    }

    @Override
    public final void d() {
        String str = ghc.a;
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
    public final long h(long j, r3a r3aVar) {
        long j2 = this.b;
        return this.a.h(j - j2, r3aVar) + j2;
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
    public final void o(ax6 ax6Var, long j) {
        this.c = ax6Var;
        this.a.o(this, j - this.b);
    }

    @Override
    public final u6c q() {
        return this.a.q();
    }

    @Override
    public final boolean r(ce6 ce6Var) {
        ?? obj = new Object();
        long j = ce6Var.a;
        obj.b = ce6Var.b;
        obj.c = ce6Var.c;
        obj.a = j - this.b;
        return this.a.r(new ce6(obj));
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

    @Override
    public final void z(cda cdaVar) {
        bx6 bx6Var = (bx6) cdaVar;
        ax6 ax6Var = this.c;
        ax6Var.getClass();
        ax6Var.z(this);
    }
}

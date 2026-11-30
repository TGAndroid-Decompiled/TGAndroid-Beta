package defpackage;
public final class hub implements bv6, av6 {
    public final bv6 a;
    public final long b;
    public av6 c;

    public hub(bv6 bv6Var, long j) {
        this.a = bv6Var;
        this.b = j;
    }

    @Override
    public final void a(bv6 bv6Var) {
        av6 av6Var = this.c;
        av6Var.getClass();
        av6Var.a(this);
    }

    @Override
    public final long c(n74[] n74VarArr, boolean[] zArr, jv9[] jv9VarArr, boolean[] zArr2, long j) {
        jv9[] jv9VarArr2 = new jv9[jv9VarArr.length];
        int i = 0;
        while (true) {
            jv9 jv9Var = null;
            if (i >= jv9VarArr.length) {
                break;
            }
            gub gubVar = (gub) jv9VarArr[i];
            if (gubVar != null) {
                jv9Var = gubVar.a;
            }
            jv9VarArr2[i] = jv9Var;
            i++;
        }
        bv6 bv6Var = this.a;
        long j2 = this.b;
        long c = bv6Var.c(n74VarArr, zArr, jv9VarArr2, zArr2, j - j2);
        for (int i2 = 0; i2 < jv9VarArr.length; i2++) {
            jv9 jv9Var2 = jv9VarArr2[i2];
            if (jv9Var2 == null) {
                jv9VarArr[i2] = null;
            } else {
                jv9 jv9Var3 = jv9VarArr[i2];
                if (jv9Var3 == null || ((gub) jv9Var3).a != jv9Var2) {
                    jv9VarArr[i2] = new gub(jv9Var2, j2);
                }
            }
        }
        return c + j2;
    }

    @Override
    public final void d() {
        String str = xec.a;
        this.a.d();
    }

    @Override
    public final boolean e() {
        return this.a.e();
    }

    @Override
    public final void f(vaa vaaVar) {
        bv6 bv6Var = (bv6) vaaVar;
        av6 av6Var = this.c;
        av6Var.getClass();
        av6Var.f(this);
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
    public final long j(long j, l1a l1aVar) {
        long j2 = this.b;
        return this.a.j(j - j2, l1aVar) + j2;
    }

    @Override
    public final void l() {
        this.a.l();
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
    public final void q(av6 av6Var, long j) {
        this.c = av6Var;
        this.a.q(this, j - this.b);
    }

    @Override
    public final l4c r() {
        return this.a.r();
    }

    @Override
    public final boolean s(bc6 bc6Var) {
        ?? obj = new Object();
        long j = bc6Var.a;
        obj.b = bc6Var.b;
        obj.c = bc6Var.c;
        obj.a = j - this.b;
        return this.a.s(new bc6(obj));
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

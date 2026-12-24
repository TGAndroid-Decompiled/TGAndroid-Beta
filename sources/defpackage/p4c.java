package defpackage;
public final class p4c implements h17, g17 {
    public final h17 a;
    public final long b;
    public g17 c;

    public p4c(h17 h17Var, long j) {
        this.a = h17Var;
        this.b = j;
    }

    @Override
    public final void a(h17 h17Var) {
        g17 g17Var = this.c;
        g17Var.getClass();
        g17Var.a(this);
    }

    @Override
    public final long c(aa4[] aa4VarArr, boolean[] zArr, t3a[] t3aVarArr, boolean[] zArr2, long j) {
        t3a[] t3aVarArr2 = new t3a[t3aVarArr.length];
        int i = 0;
        while (true) {
            t3a t3aVar = null;
            if (i >= t3aVarArr.length) {
                break;
            }
            o4c o4cVar = (o4c) t3aVarArr[i];
            if (o4cVar != null) {
                t3aVar = o4cVar.a;
            }
            t3aVarArr2[i] = t3aVar;
            i++;
        }
        h17 h17Var = this.a;
        long j2 = this.b;
        long c = h17Var.c(aa4VarArr, zArr, t3aVarArr2, zArr2, j - j2);
        for (int i2 = 0; i2 < t3aVarArr.length; i2++) {
            t3a t3aVar2 = t3aVarArr2[i2];
            if (t3aVar2 == null) {
                t3aVarArr[i2] = null;
            } else {
                t3a t3aVar3 = t3aVarArr[i2];
                if (t3aVar3 == null || ((o4c) t3aVar3).a != t3aVar2) {
                    t3aVarArr[i2] = new o4c(t3aVar2, j2);
                }
            }
        }
        return c + j2;
    }

    @Override
    public final void e() {
        String str = spc.a;
        this.a.e();
    }

    @Override
    public final void f(hja hjaVar) {
        h17 h17Var = (h17) hjaVar;
        g17 g17Var = this.c;
        g17Var.getClass();
        g17Var.f(this);
    }

    @Override
    public final boolean g() {
        return this.a.g();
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
    public final long i(long j, w9a w9aVar) {
        long j2 = this.b;
        return this.a.i(j - j2, w9aVar) + j2;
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
    public final void q(g17 g17Var, long j) {
        this.c = g17Var;
        this.a.q(this, j - this.b);
    }

    @Override
    public final tec s() {
        return this.a.s();
    }

    @Override
    public final boolean t(ei6 ei6Var) {
        ?? obj = new Object();
        long j = ei6Var.a;
        obj.b = ei6Var.b;
        obj.c = ei6Var.c;
        obj.a = j - this.b;
        return this.a.t(new ei6(obj));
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

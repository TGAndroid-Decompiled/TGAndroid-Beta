package defpackage;
public final class pye implements px6, ox6 {
    public final px6 a;
    public final long b;
    public ox6 c;

    public pye(px6 px6Var, long j) {
        this.a = px6Var;
        this.b = j;
    }

    @Override
    public final long b(long j) {
        long j2;
        int i = (j > Long.MIN_VALUE ? 1 : (j == Long.MIN_VALUE ? 0 : -1));
        long j3 = this.b;
        if (i == 0) {
            j2 = Long.MIN_VALUE;
        } else {
            j2 = j - j3;
        }
        long b = this.a.b(j2);
        if (b == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return b + j3;
    }

    @Override
    public final boolean d() {
        return this.a.d();
    }

    @Override
    public final long f(r84[] r84VarArr, boolean[] zArr, ax9[] ax9VarArr, boolean[] zArr2, long j) {
        ax9[] ax9VarArr2 = new ax9[ax9VarArr.length];
        int i = 0;
        while (true) {
            ax9 ax9Var = null;
            if (i >= ax9VarArr.length) {
                break;
            }
            oye oyeVar = (oye) ax9VarArr[i];
            if (oyeVar != null) {
                ax9Var = oyeVar.a;
            }
            ax9VarArr2[i] = ax9Var;
            i++;
        }
        px6 px6Var = this.a;
        long j2 = this.b;
        long f = px6Var.f(r84VarArr, zArr, ax9VarArr2, zArr2, j - j2);
        for (int i2 = 0; i2 < ax9VarArr.length; i2++) {
            ax9 ax9Var2 = ax9VarArr2[i2];
            if (ax9Var2 == null) {
                ax9VarArr[i2] = null;
            } else {
                ax9 ax9Var3 = ax9VarArr[i2];
                if (ax9Var3 == null || ((oye) ax9Var3).a != ax9Var2) {
                    ax9VarArr[i2] = new oye(ax9Var2, j2);
                }
            }
        }
        return f + j2;
    }

    @Override
    public final void g() {
        String str = pjf.a;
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
    public final long i(long j, b3a b3aVar) {
        long j2 = this.b;
        return this.a.i(j - j2, b3aVar) + j2;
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
    public final void p(px6 px6Var) {
        ox6 ox6Var = this.c;
        ox6Var.getClass();
        ox6Var.p(this);
    }

    @Override
    public final void q(ox6 ox6Var, long j) {
        this.c = ox6Var;
        this.a.q(this, j - this.b);
    }

    @Override
    public final void r(bca bcaVar) {
        px6 px6Var = (px6) bcaVar;
        ox6 ox6Var = this.c;
        ox6Var.getClass();
        ox6Var.r(this);
    }

    @Override
    public final j8f s() {
        return this.a.s();
    }

    @Override
    public final boolean u(ie6 ie6Var) {
        ?? obj = new Object();
        long j = ie6Var.a;
        obj.b = ie6Var.b;
        obj.c = ie6Var.c;
        obj.a = j - this.b;
        return this.a.u(new ie6(obj));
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

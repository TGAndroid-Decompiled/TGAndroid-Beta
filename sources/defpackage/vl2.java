package defpackage;
public final class vl2 implements h17, g17 {
    public final h17 a;
    public g17 b;
    public ul2[] c = new ul2[0];
    public long d;
    public boolean e;
    public boolean f;
    public long h;
    public long n;
    public long r;
    public xl2 s;

    public vl2(h17 h17Var, boolean z, long j, long j2, int i) {
        long j3;
        this.a = h17Var;
        if (z) {
            j3 = j;
        } else {
            j3 = -9223372036854775807L;
        }
        this.d = j3;
        this.h = -9223372036854775807L;
        this.n = j;
        this.r = j2;
    }

    @Override
    public final void a(h17 h17Var) {
        if (this.s != null) {
            return;
        }
        g17 g17Var = this.b;
        g17Var.getClass();
        g17Var.a(this);
    }

    public final boolean b() {
        if (this.d != -9223372036854775807L && !this.e) {
            return true;
        }
        return false;
    }

    @Override
    public final long c(defpackage.aa4[] r18, boolean[] r19, defpackage.t3a[] r20, boolean[] r21, long r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vl2.c(aa4[], boolean[], t3a[], boolean[], long):long");
    }

    @Override
    public final void e() {
        this.f = true;
        this.a.e();
    }

    @Override
    public final void f(hja hjaVar) {
        h17 h17Var = (h17) hjaVar;
        g17 g17Var = this.b;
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
        if (h != Long.MIN_VALUE) {
            long j = this.r;
            if (j == Long.MIN_VALUE || h < j) {
                return h;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override
    public final long i(long j, w9a w9aVar) {
        long j2;
        long j3 = this.n;
        if (j == j3) {
            return j3;
        }
        long j4 = spc.j(w9aVar.a, 0L, j - j3);
        long j5 = w9aVar.b;
        long j6 = this.r;
        if (j6 == Long.MIN_VALUE) {
            j2 = Long.MAX_VALUE;
        } else {
            j2 = j6 - j;
        }
        long j7 = spc.j(j5, 0L, j2);
        if (j4 != w9aVar.a || j7 != w9aVar.b) {
            w9aVar = new w9a(j4, j7);
        }
        return this.a.i(j, w9aVar);
    }

    @Override
    public final void k() {
        xl2 xl2Var = this.s;
        if (xl2Var == null) {
            this.a.k();
            return;
        }
        throw xl2Var;
    }

    @Override
    public final long l(long j) {
        ul2[] ul2VarArr;
        this.d = -9223372036854775807L;
        for (ul2 ul2Var : this.c) {
            if (ul2Var != null) {
                ul2Var.c = false;
            }
        }
        long l = this.a.l(j);
        long j2 = this.n;
        long j3 = this.r;
        long max = Math.max(l, j2);
        if (j3 != Long.MIN_VALUE) {
            return Math.min(max, j3);
        }
        return max;
    }

    @Override
    public final void n(long j) {
        this.a.n(j);
    }

    @Override
    public final long p() {
        if (b()) {
            this.e = true;
            long j = this.d;
            this.d = -9223372036854775807L;
            this.h = j;
            long p = p();
            if (p != -9223372036854775807L) {
                return p;
            }
            return j;
        }
        long p2 = this.a.p();
        if (p2 != -9223372036854775807L) {
            long j2 = this.n;
            long j3 = this.r;
            long max = Math.max(p2, j2);
            if (j3 != Long.MIN_VALUE) {
                max = Math.min(max, j3);
            }
            if (max != this.h) {
                this.h = max;
                return max;
            }
        }
        return -9223372036854775807L;
    }

    @Override
    public final void q(g17 g17Var, long j) {
        this.b = g17Var;
        this.a.q(this, j);
    }

    @Override
    public final tec s() {
        return this.a.s();
    }

    @Override
    public final boolean t(ei6 ei6Var) {
        return this.a.t(ei6Var);
    }

    @Override
    public final long v() {
        long v = this.a.v();
        if (v != Long.MIN_VALUE) {
            long j = this.r;
            if (j == Long.MIN_VALUE || v < j) {
                return v;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override
    public final void w(long j) {
        this.a.w(j);
    }
}

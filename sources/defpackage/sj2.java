package defpackage;
public final class sj2 implements px6, ox6 {
    public final px6 a;
    public final boolean b;
    public ox6 c;
    public rj2[] d = new rj2[0];
    public long e;
    public boolean f;
    public boolean h;
    public long n;
    public long r;
    public long s;
    public uj2 w;
    public boolean x;

    public sj2(px6 px6Var, boolean z, long j, long j2, boolean z2) {
        long j3;
        this.a = px6Var;
        if (z) {
            j3 = j;
        } else {
            j3 = -9223372036854775807L;
        }
        this.e = j3;
        this.n = -9223372036854775807L;
        this.b = z2;
        c(j, j2);
    }

    public static void e(oj3 oj3Var, long j, long j2) {
        qq4 qq4Var = (qq4) oj3Var.c;
        qq4Var.getClass();
        int i = qq4Var.S;
        int i2 = qq4Var.R;
        if (i2 == 0 && i == 0) {
            return;
        }
        if (j != 0) {
            i2 = 0;
        }
        if (j2 != Long.MIN_VALUE) {
            i = 0;
        }
        pq4 a = qq4Var.a();
        a.Q = i2;
        a.R = i;
        oj3Var.c = new qq4(a);
    }

    public final boolean a() {
        if (this.e != -9223372036854775807L && !this.f) {
            return true;
        }
        return false;
    }

    @Override
    public final long b(long j) {
        return Long.MIN_VALUE;
    }

    public final void c(long j, long j2) {
        boolean z;
        this.r = j;
        this.s = j2;
        if (this.b) {
            long b = this.a.b(j2);
            boolean z2 = true;
            if (b != Long.MIN_VALUE && b != j2) {
                z = false;
            } else {
                z = true;
            }
            a7i.r(z, "Period updating end positions not supported, %s!=%s", b, j2);
            if (b != j2) {
                z2 = false;
            }
            this.x = z2;
        }
    }

    @Override
    public final boolean d() {
        return this.a.d();
    }

    @Override
    public final long f(defpackage.r84[] r18, boolean[] r19, defpackage.ax9[] r20, boolean[] r21, long r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sj2.f(r84[], boolean[], ax9[], boolean[], long):long");
    }

    @Override
    public final void g() {
        this.h = true;
        this.a.g();
    }

    @Override
    public final long h() {
        long h = this.a.h();
        if (this.x) {
            long j = this.s;
            if (j != Long.MIN_VALUE && h != Long.MIN_VALUE) {
                return Math.min(j, h);
            }
        } else {
            if (h != Long.MIN_VALUE) {
                long j2 = this.s;
                if (j2 == Long.MIN_VALUE || h < j2) {
                }
            }
            return Long.MIN_VALUE;
        }
        return h;
    }

    @Override
    public final long i(long j, b3a b3aVar) {
        long j2;
        long j3 = this.r;
        if (j == j3) {
            return j3;
        }
        long k = pjf.k(b3aVar.a, 0L, j - j3);
        long j4 = b3aVar.b;
        long j5 = this.s;
        if (j5 == Long.MIN_VALUE) {
            j2 = Long.MAX_VALUE;
        } else {
            j2 = j5 - j;
        }
        long k2 = pjf.k(j4, 0L, j2);
        if (k != b3aVar.a || k2 != b3aVar.b) {
            b3aVar = new b3a(k, k2);
        }
        return this.a.i(j, b3aVar);
    }

    @Override
    public final void k() {
        uj2 uj2Var = this.w;
        if (uj2Var == null) {
            this.a.k();
            return;
        }
        throw uj2Var;
    }

    @Override
    public final long l(long j) {
        rj2[] rj2VarArr;
        this.e = -9223372036854775807L;
        for (rj2 rj2Var : this.d) {
            if (rj2Var != null) {
                rj2Var.c = false;
            }
        }
        long l = this.a.l(j);
        long j2 = this.r;
        long j3 = this.s;
        long max = Math.max(l, j2);
        if (j3 != Long.MIN_VALUE) {
            return Math.min(max, j3);
        }
        return max;
    }

    @Override
    public final void m(long j) {
        this.a.m(j);
    }

    @Override
    public final long o() {
        if (a()) {
            this.f = true;
            long j = this.e;
            this.e = -9223372036854775807L;
            this.n = j;
            long o = o();
            if (o != -9223372036854775807L) {
                return o;
            }
            return j;
        }
        long o2 = this.a.o();
        if (o2 != -9223372036854775807L) {
            long j2 = this.r;
            long j3 = this.s;
            long max = Math.max(o2, j2);
            if (j3 != Long.MIN_VALUE) {
                max = Math.min(max, j3);
            }
            if (max != this.n) {
                this.n = max;
                return max;
            }
        }
        return -9223372036854775807L;
    }

    @Override
    public final void p(px6 px6Var) {
        if (this.w != null) {
            return;
        }
        ox6 ox6Var = this.c;
        ox6Var.getClass();
        ox6Var.p(this);
    }

    @Override
    public final void q(ox6 ox6Var, long j) {
        this.c = ox6Var;
        this.a.q(this, j);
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
        return this.a.u(ie6Var);
    }

    @Override
    public final long v() {
        long v = this.a.v();
        if (this.x) {
            long j = this.s;
            if (j != Long.MIN_VALUE && v != Long.MIN_VALUE) {
                return Math.min(j, v);
            }
        } else {
            if (v != Long.MIN_VALUE) {
                long j2 = this.s;
                if (j2 == Long.MIN_VALUE || v < j2) {
                }
            }
            return Long.MIN_VALUE;
        }
        return v;
    }

    @Override
    public final void w(long j) {
        this.a.w(j);
    }
}

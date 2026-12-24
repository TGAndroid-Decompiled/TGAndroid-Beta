package defpackage;
public final class bo2 implements j77, i77 {
    public final j77 a;
    public final boolean b;
    public i77 c;
    public ao2[] d = new ao2[0];
    public long e;
    public boolean f;
    public boolean h;
    public long n;
    public long r;
    public long s;
    public do2 w;
    public boolean x;

    public bo2(j77 j77Var, boolean z, long j, long j2, boolean z2) {
        long j3;
        this.a = j77Var;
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

    public static void g(aj4 aj4Var, long j, long j2) {
        ix4 ix4Var = (ix4) aj4Var.c;
        ix4Var.getClass();
        int i = ix4Var.S;
        int i2 = ix4Var.R;
        if (i2 == 0 && i == 0) {
            return;
        }
        if (j != 0) {
            i2 = 0;
        }
        if (j2 != Long.MIN_VALUE) {
            i = 0;
        }
        hx4 a = ix4Var.a();
        a.Q = i2;
        a.R = i;
        aj4Var.c = new ix4(a);
    }

    @Override
    public final void R(zqa zqaVar) {
        j77 j77Var = (j77) zqaVar;
        i77 i77Var = this.c;
        i77Var.getClass();
        i77Var.R(this);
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
            alf.r(z, "Period updating end positions not supported, %s!=%s", b, j2);
            if (b != j2) {
                z2 = false;
            }
            this.x = z2;
        }
    }

    @Override
    public final long d(defpackage.ne4[] r18, boolean[] r19, defpackage.cba[] r20, boolean[] r21, long r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bo2.d(ne4[], boolean[], cba[], boolean[], long):long");
    }

    @Override
    public final void e() {
        this.h = true;
        this.a.e();
    }

    @Override
    public final boolean f() {
        return this.a.f();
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
    public final long i(long j, jha jhaVar) {
        long j2;
        long j3 = this.r;
        if (j == j3) {
            return j3;
        }
        long k = ayc.k(jhaVar.a, 0L, j - j3);
        long j4 = jhaVar.b;
        long j5 = this.s;
        if (j5 == Long.MIN_VALUE) {
            j2 = Long.MAX_VALUE;
        } else {
            j2 = j5 - j;
        }
        long k2 = ayc.k(j4, 0L, j2);
        if (k != jhaVar.a || k2 != jhaVar.b) {
            jhaVar = new jha(k, k2);
        }
        return this.a.i(j, jhaVar);
    }

    @Override
    public final void k() {
        do2 do2Var = this.w;
        if (do2Var == null) {
            this.a.k();
            return;
        }
        throw do2Var;
    }

    @Override
    public final long m(long j) {
        ao2[] ao2VarArr;
        this.e = -9223372036854775807L;
        for (ao2 ao2Var : this.d) {
            if (ao2Var != null) {
                ao2Var.c = false;
            }
        }
        long m = this.a.m(j);
        long j2 = this.r;
        long j3 = this.s;
        long max = Math.max(m, j2);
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
        if (a()) {
            this.f = true;
            long j = this.e;
            this.e = -9223372036854775807L;
            this.n = j;
            long p = p();
            if (p != -9223372036854775807L) {
                return p;
            }
            return j;
        }
        long p2 = this.a.p();
        if (p2 != -9223372036854775807L) {
            long j2 = this.r;
            long j3 = this.s;
            long max = Math.max(p2, j2);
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
    public final void q(i77 i77Var, long j) {
        this.c = i77Var;
        this.a.q(this, j);
    }

    @Override
    public final void r(j77 j77Var) {
        if (this.w != null) {
            return;
        }
        i77 i77Var = this.c;
        i77Var.getClass();
        i77Var.r(this);
    }

    @Override
    public final smc s() {
        return this.a.s();
    }

    @Override
    public final boolean t(fo6 fo6Var) {
        return this.a.t(fo6Var);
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

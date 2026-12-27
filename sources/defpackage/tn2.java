package defpackage;
public final class tn2 implements c77, b77 {
    public final c77 a;
    public final boolean b;
    public b77 c;
    public sn2[] d = new sn2[0];
    public long e;
    public boolean f;
    public boolean h;
    public long n;
    public long r;
    public long s;
    public vn2 w;
    public boolean x;

    public tn2(c77 c77Var, boolean z, long j, long j2, boolean z2) {
        long j3;
        this.a = c77Var;
        if (z) {
            j3 = j;
        } else {
            j3 = -9223372036854775807L;
        }
        this.e = j3;
        this.n = -9223372036854775807L;
        this.b = z2;
        b(j, j2);
    }

    public static void d(ti4 ti4Var, long j, long j2) {
        cx4 cx4Var = (cx4) ti4Var.c;
        cx4Var.getClass();
        int i = cx4Var.S;
        int i2 = cx4Var.R;
        if (i2 == 0 && i == 0) {
            return;
        }
        if (j != 0) {
            i2 = 0;
        }
        if (j2 != Long.MIN_VALUE) {
            i = 0;
        }
        bx4 a = cx4Var.a();
        a.Q = i2;
        a.R = i;
        ti4Var.c = new cx4(a);
    }

    public final boolean a() {
        if (this.e != -9223372036854775807L && !this.f) {
            return true;
        }
        return false;
    }

    public final void b(long j, long j2) {
        boolean z;
        this.r = j;
        this.s = j2;
        if (this.b) {
            long c = this.a.c(j2);
            boolean z2 = true;
            if (c != Long.MIN_VALUE && c != j2) {
                z = false;
            } else {
                z = true;
            }
            i4h.r(z, "Period updating end positions not supported, %s!=%s", c, j2);
            if (c != j2) {
                z2 = false;
            }
            this.x = z2;
        }
    }

    @Override
    public final void b0(rqa rqaVar) {
        c77 c77Var = (c77) rqaVar;
        b77 b77Var = this.c;
        b77Var.getClass();
        b77Var.b0(this);
    }

    @Override
    public final long c(long j) {
        return Long.MIN_VALUE;
    }

    @Override
    public final long e(defpackage.ge4[] r18, boolean[] r19, defpackage.uaa[] r20, boolean[] r21, long r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tn2.e(ge4[], boolean[], uaa[], boolean[], long):long");
    }

    @Override
    public final boolean f() {
        return this.a.f();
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
    public final long i(long j, bha bhaVar) {
        long j2;
        long j3 = this.r;
        if (j == j3) {
            return j3;
        }
        long k = ghe.k(bhaVar.a, 0L, j - j3);
        long j4 = bhaVar.b;
        long j5 = this.s;
        if (j5 == Long.MIN_VALUE) {
            j2 = Long.MAX_VALUE;
        } else {
            j2 = j5 - j;
        }
        long k2 = ghe.k(j4, 0L, j2);
        if (k != bhaVar.a || k2 != bhaVar.b) {
            bhaVar = new bha(k, k2);
        }
        return this.a.i(j, bhaVar);
    }

    @Override
    public final void k() {
        vn2 vn2Var = this.w;
        if (vn2Var == null) {
            this.a.k();
            return;
        }
        throw vn2Var;
    }

    @Override
    public final long l(long j) {
        sn2[] sn2VarArr;
        this.e = -9223372036854775807L;
        for (sn2 sn2Var : this.d) {
            if (sn2Var != null) {
                sn2Var.c = false;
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
    public final void q(b77 b77Var, long j) {
        this.c = b77Var;
        this.a.q(this, j);
    }

    @Override
    public final w5e r() {
        return this.a.r();
    }

    @Override
    public final boolean s(yn6 yn6Var) {
        return this.a.s(yn6Var);
    }

    @Override
    public final long t() {
        long t = this.a.t();
        if (this.x) {
            long j = this.s;
            if (j != Long.MIN_VALUE && t != Long.MIN_VALUE) {
                return Math.min(j, t);
            }
        } else {
            if (t != Long.MIN_VALUE) {
                long j2 = this.s;
                if (j2 == Long.MIN_VALUE || t < j2) {
                }
            }
            return Long.MIN_VALUE;
        }
        return t;
    }

    @Override
    public final void v(long j) {
        this.a.v(j);
    }

    @Override
    public final void w(c77 c77Var) {
        if (this.w != null) {
            return;
        }
        b77 b77Var = this.c;
        b77Var.getClass();
        b77Var.w(this);
    }
}

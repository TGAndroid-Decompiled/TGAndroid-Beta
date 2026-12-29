package defpackage;
public final class fl2 implements m17, l17 {
    public final m17 a;
    public final boolean b;
    public l17 c;
    public el2[] d = new el2[0];
    public long e;
    public boolean f;
    public boolean h;
    public long n;
    public long r;
    public long s;
    public hl2 w;
    public boolean x;

    public fl2(m17 m17Var, boolean z, long j, long j2, boolean z2) {
        long j3;
        this.a = m17Var;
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

    public static void e(ey3 ey3Var, long j, long j2) {
        et4 et4Var = (et4) ey3Var.c;
        et4Var.getClass();
        int i = et4Var.S;
        int i2 = et4Var.R;
        if (i2 == 0 && i == 0) {
            return;
        }
        if (j != 0) {
            i2 = 0;
        }
        if (j2 != Long.MIN_VALUE) {
            i = 0;
        }
        dt4 a = et4Var.a();
        a.Q = i2;
        a.R = i;
        ey3Var.c = new et4(a);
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
            wyh.r(z, "Period updating end positions not supported, %s!=%s", b, j2);
            if (b != j2) {
                z2 = false;
            }
            this.x = z2;
        }
    }

    @Override
    public final void d(m17 m17Var) {
        if (this.w != null) {
            return;
        }
        l17 l17Var = this.c;
        l17Var.getClass();
        l17Var.d(this);
    }

    @Override
    public final boolean f() {
        return this.a.f();
    }

    @Override
    public final long g(defpackage.sa4[] r18, boolean[] r19, defpackage.y2a[] r20, boolean[] r21, long r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fl2.g(sa4[], boolean[], y2a[], boolean[], long):long");
    }

    @Override
    public final void h() {
        this.h = true;
        this.a.h();
    }

    @Override
    public final long j() {
        long j = this.a.j();
        if (this.x) {
            long j2 = this.s;
            if (j2 != Long.MIN_VALUE && j != Long.MIN_VALUE) {
                return Math.min(j2, j);
            }
        } else {
            if (j != Long.MIN_VALUE) {
                long j3 = this.s;
                if (j3 == Long.MIN_VALUE || j < j3) {
                }
            }
            return Long.MIN_VALUE;
        }
        return j;
    }

    @Override
    public final long k(long j, c9a c9aVar) {
        long j2;
        long j3 = this.r;
        if (j == j3) {
            return j3;
        }
        long k = lbf.k(c9aVar.a, 0L, j - j3);
        long j4 = c9aVar.b;
        long j5 = this.s;
        if (j5 == Long.MIN_VALUE) {
            j2 = Long.MAX_VALUE;
        } else {
            j2 = j5 - j;
        }
        long k2 = lbf.k(j4, 0L, j2);
        if (k != c9aVar.a || k2 != c9aVar.b) {
            c9aVar = new c9a(k, k2);
        }
        return this.a.k(j, c9aVar);
    }

    @Override
    public final void l() {
        hl2 hl2Var = this.w;
        if (hl2Var == null) {
            this.a.l();
            return;
        }
        throw hl2Var;
    }

    @Override
    public final long m(long j) {
        el2[] el2VarArr;
        this.e = -9223372036854775807L;
        for (el2 el2Var : this.d) {
            if (el2Var != null) {
                el2Var.c = false;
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
    public final void p(iia iiaVar) {
        m17 m17Var = (m17) iiaVar;
        l17 l17Var = this.c;
        l17Var.getClass();
        l17Var.p(this);
    }

    @Override
    public final long q() {
        if (a()) {
            this.f = true;
            long j = this.e;
            this.e = -9223372036854775807L;
            this.n = j;
            long q = q();
            if (q != -9223372036854775807L) {
                return q;
            }
            return j;
        }
        long q2 = this.a.q();
        if (q2 != -9223372036854775807L) {
            long j2 = this.r;
            long j3 = this.s;
            long max = Math.max(q2, j2);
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
    public final void r(l17 l17Var, long j) {
        this.c = l17Var;
        this.a.r(this, j);
    }

    @Override
    public final b0f s() {
        return this.a.s();
    }

    @Override
    public final boolean t(wh6 wh6Var) {
        return this.a.t(wh6Var);
    }

    @Override
    public final long u() {
        long u = this.a.u();
        if (this.x) {
            long j = this.s;
            if (j != Long.MIN_VALUE && u != Long.MIN_VALUE) {
                return Math.min(j, u);
            }
        } else {
            if (u != Long.MIN_VALUE) {
                long j2 = this.s;
                if (j2 == Long.MIN_VALUE || u < j2) {
                }
            }
            return Long.MIN_VALUE;
        }
        return u;
    }

    @Override
    public final void v(long j) {
        this.a.v(j);
    }
}

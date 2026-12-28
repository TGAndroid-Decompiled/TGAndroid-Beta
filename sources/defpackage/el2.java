package defpackage;
public final class el2 implements f07, e07 {
    public final f07 a;
    public final boolean b;
    public e07 c;
    public dl2[] d = new dl2[0];
    public long e;
    public boolean f;
    public boolean h;
    public long n;
    public long r;
    public long s;
    public gl2 w;
    public boolean x;

    public el2(f07 f07Var, boolean z, long j, long j2, boolean z2) {
        long j3;
        this.a = f07Var;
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

    public static void e(dy3 dy3Var, long j, long j2) {
        dt4 dt4Var = (dt4) dy3Var.c;
        dt4Var.getClass();
        int i = dt4Var.S;
        int i2 = dt4Var.R;
        if (i2 == 0 && i == 0) {
            return;
        }
        if (j != 0) {
            i2 = 0;
        }
        if (j2 != Long.MIN_VALUE) {
            i = 0;
        }
        ct4 a = dt4Var.a();
        a.Q = i2;
        a.R = i;
        dy3Var.c = new dt4(a);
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
            evh.r(z, "Period updating end positions not supported, %s!=%s", b, j2);
            if (b != j2) {
                z2 = false;
            }
            this.x = z2;
        }
    }

    @Override
    public final void d(f07 f07Var) {
        if (this.w != null) {
            return;
        }
        e07 e07Var = this.c;
        e07Var.getClass();
        e07Var.d(this);
    }

    @Override
    public final boolean f() {
        return this.a.f();
    }

    @Override
    public final long g(defpackage.ra4[] r18, boolean[] r19, defpackage.f1a[] r20, boolean[] r21, long r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.el2.g(ra4[], boolean[], f1a[], boolean[], long):long");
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
    public final long k(long j, g7a g7aVar) {
        long j2;
        long j3 = this.r;
        if (j == j3) {
            return j3;
        }
        long k = t7f.k(g7aVar.a, 0L, j - j3);
        long j4 = g7aVar.b;
        long j5 = this.s;
        if (j5 == Long.MIN_VALUE) {
            j2 = Long.MAX_VALUE;
        } else {
            j2 = j5 - j;
        }
        long k2 = t7f.k(j4, 0L, j2);
        if (k != g7aVar.a || k2 != g7aVar.b) {
            g7aVar = new g7a(k, k2);
        }
        return this.a.k(j, g7aVar);
    }

    @Override
    public final void l() {
        gl2 gl2Var = this.w;
        if (gl2Var == null) {
            this.a.l();
            return;
        }
        throw gl2Var;
    }

    @Override
    public final long m(long j) {
        dl2[] dl2VarArr;
        this.e = -9223372036854775807L;
        for (dl2 dl2Var : this.d) {
            if (dl2Var != null) {
                dl2Var.c = false;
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
    public final void p(oga ogaVar) {
        f07 f07Var = (f07) ogaVar;
        e07 e07Var = this.c;
        e07Var.getClass();
        e07Var.p(this);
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
    public final void r(e07 e07Var, long j) {
        this.c = e07Var;
        this.a.r(this, j);
    }

    @Override
    public final xwe s() {
        return this.a.s();
    }

    @Override
    public final boolean t(sh6 sh6Var) {
        return this.a.t(sh6Var);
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

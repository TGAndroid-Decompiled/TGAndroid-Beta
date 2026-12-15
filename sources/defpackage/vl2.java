package defpackage;
public final class vl2 implements f07, e07 {
    public final f07 a;
    public e07 b;
    public ul2[] c = new ul2[0];
    public long d;
    public boolean e;
    public boolean f;
    public long h;
    public long n;
    public long r;
    public xl2 s;

    public vl2(f07 f07Var, boolean z, long j, long j2, int i) {
        long j3;
        this.a = f07Var;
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
    public final void a(f07 f07Var) {
        if (this.s != null) {
            return;
        }
        e07 e07Var = this.b;
        e07Var.getClass();
        e07Var.a(this);
    }

    public final boolean b() {
        if (this.d != -9223372036854775807L && !this.e) {
            return true;
        }
        return false;
    }

    @Override
    public final void c(lha lhaVar) {
        f07 f07Var = (f07) lhaVar;
        e07 e07Var = this.b;
        e07Var.getClass();
        e07Var.c(this);
    }

    @Override
    public final boolean d() {
        return this.a.d();
    }

    @Override
    public final long e(defpackage.da4[] r18, boolean[] r19, defpackage.a2a[] r20, boolean[] r21, long r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vl2.e(da4[], boolean[], a2a[], boolean[], long):long");
    }

    @Override
    public final void f() {
        this.f = true;
        this.a.f();
    }

    @Override
    public final long g() {
        long g = this.a.g();
        if (g != Long.MIN_VALUE) {
            long j = this.r;
            if (j == Long.MIN_VALUE || g < j) {
                return g;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override
    public final long h(long j, b8a b8aVar) {
        long j2;
        long j3 = this.n;
        if (j == j3) {
            return j3;
        }
        long j4 = smc.j(b8aVar.a, 0L, j - j3);
        long j5 = b8aVar.b;
        long j6 = this.r;
        if (j6 == Long.MIN_VALUE) {
            j2 = Long.MAX_VALUE;
        } else {
            j2 = j6 - j;
        }
        long j7 = smc.j(j5, 0L, j2);
        if (j4 != b8aVar.a || j7 != b8aVar.b) {
            b8aVar = new b8a(j4, j7);
        }
        return this.a.h(j, b8aVar);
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
    public final long m(long j) {
        ul2[] ul2VarArr;
        this.d = -9223372036854775807L;
        for (ul2 ul2Var : this.c) {
            if (ul2Var != null) {
                ul2Var.c = false;
            }
        }
        long m = this.a.m(j);
        long j2 = this.n;
        long j3 = this.r;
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
    public final void q(e07 e07Var, long j) {
        this.b = e07Var;
        this.a.q(this, j);
    }

    @Override
    public final ecc s() {
        return this.a.s();
    }

    @Override
    public final boolean u(sh6 sh6Var) {
        return this.a.u(sh6Var);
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

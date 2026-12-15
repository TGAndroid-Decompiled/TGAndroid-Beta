package defpackage;
public final class vl2 implements d07, c07 {
    public final d07 a;
    public c07 b;
    public ul2[] c = new ul2[0];
    public long d;
    public boolean e;
    public boolean f;
    public long h;
    public long n;
    public long r;
    public xl2 s;

    public vl2(d07 d07Var, boolean z, long j, long j2, int i) {
        long j3;
        this.a = d07Var;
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
    public final void a(d07 d07Var) {
        if (this.s != null) {
            return;
        }
        c07 c07Var = this.b;
        c07Var.getClass();
        c07Var.a(this);
    }

    public final boolean b() {
        if (this.d != -9223372036854775807L && !this.e) {
            return true;
        }
        return false;
    }

    @Override
    public final void c(jha jhaVar) {
        d07 d07Var = (d07) jhaVar;
        c07 c07Var = this.b;
        c07Var.getClass();
        c07Var.c(this);
    }

    @Override
    public final boolean d() {
        return this.a.d();
    }

    @Override
    public final long e(defpackage.da4[] r18, boolean[] r19, defpackage.y1a[] r20, boolean[] r21, long r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vl2.e(da4[], boolean[], y1a[], boolean[], long):long");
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
    public final long h(long j, z7a z7aVar) {
        long j2;
        long j3 = this.n;
        if (j == j3) {
            return j3;
        }
        long j4 = pmc.j(z7aVar.a, 0L, j - j3);
        long j5 = z7aVar.b;
        long j6 = this.r;
        if (j6 == Long.MIN_VALUE) {
            j2 = Long.MAX_VALUE;
        } else {
            j2 = j6 - j;
        }
        long j7 = pmc.j(j5, 0L, j2);
        if (j4 != z7aVar.a || j7 != z7aVar.b) {
            z7aVar = new z7a(j4, j7);
        }
        return this.a.h(j, z7aVar);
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
    public final void q(c07 c07Var, long j) {
        this.b = c07Var;
        this.a.q(this, j);
    }

    @Override
    public final ccc s() {
        return this.a.s();
    }

    @Override
    public final boolean u(qh6 qh6Var) {
        return this.a.u(qh6Var);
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

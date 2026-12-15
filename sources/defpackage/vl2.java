package defpackage;
public final class vl2 implements c07, b07 {
    public final c07 a;
    public b07 b;
    public ul2[] c = new ul2[0];
    public long d;
    public boolean e;
    public boolean f;
    public long h;
    public long n;
    public long r;
    public xl2 s;

    public vl2(c07 c07Var, boolean z, long j, long j2, int i) {
        long j3;
        this.a = c07Var;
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
    public final void a(c07 c07Var) {
        if (this.s != null) {
            return;
        }
        b07 b07Var = this.b;
        b07Var.getClass();
        b07Var.a(this);
    }

    public final boolean b() {
        if (this.d != -9223372036854775807L && !this.e) {
            return true;
        }
        return false;
    }

    @Override
    public final void c(iha ihaVar) {
        c07 c07Var = (c07) ihaVar;
        b07 b07Var = this.b;
        b07Var.getClass();
        b07Var.c(this);
    }

    @Override
    public final boolean d() {
        return this.a.d();
    }

    @Override
    public final long e(defpackage.ca4[] r18, boolean[] r19, defpackage.x1a[] r20, boolean[] r21, long r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vl2.e(ca4[], boolean[], x1a[], boolean[], long):long");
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
    public final long h(long j, y7a y7aVar) {
        long j2;
        long j3 = this.n;
        if (j == j3) {
            return j3;
        }
        long j4 = nmc.j(y7aVar.a, 0L, j - j3);
        long j5 = y7aVar.b;
        long j6 = this.r;
        if (j6 == Long.MIN_VALUE) {
            j2 = Long.MAX_VALUE;
        } else {
            j2 = j6 - j;
        }
        long j7 = nmc.j(j5, 0L, j2);
        if (j4 != y7aVar.a || j7 != y7aVar.b) {
            y7aVar = new y7a(j4, j7);
        }
        return this.a.h(j, y7aVar);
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
    public final void q(b07 b07Var, long j) {
        this.b = b07Var;
        this.a.q(this, j);
    }

    @Override
    public final acc s() {
        return this.a.s();
    }

    @Override
    public final boolean u(ph6 ph6Var) {
        return this.a.u(ph6Var);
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

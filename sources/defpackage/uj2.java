package defpackage;
public final class uj2 implements ew6, dw6 {
    public final ew6 a;
    public dw6 b;
    public tj2[] c = new tj2[0];
    public long d;
    public boolean e;
    public boolean f;
    public long h;
    public long n;
    public long r;
    public wj2 s;

    public uj2(ew6 ew6Var, boolean z, long j, long j2, int i) {
        long j3;
        this.a = ew6Var;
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
    public final void a(ew6 ew6Var) {
        if (this.s != null) {
            return;
        }
        dw6 dw6Var = this.b;
        dw6Var.getClass();
        dw6Var.a(this);
    }

    public final boolean b() {
        if (this.d != -9223372036854775807L && !this.e) {
            return true;
        }
        return false;
    }

    @Override
    public final long c(defpackage.p74[] r18, boolean[] r19, defpackage.rw9[] r20, boolean[] r21, long r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uj2.c(p74[], boolean[], rw9[], boolean[], long):long");
    }

    @Override
    public final void d() {
        this.f = true;
        this.a.d();
    }

    @Override
    public final boolean e() {
        return this.a.e();
    }

    @Override
    public final long f() {
        long f = this.a.f();
        if (f != Long.MIN_VALUE) {
            long j = this.r;
            if (j == Long.MIN_VALUE || f < j) {
                return f;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override
    public final void h(bca bcaVar) {
        ew6 ew6Var = (ew6) bcaVar;
        dw6 dw6Var = this.b;
        dw6Var.getClass();
        dw6Var.h(this);
    }

    @Override
    public final long i(long j, s2a s2aVar) {
        long j2;
        long j3 = this.n;
        if (j == j3) {
            return j3;
        }
        long j4 = egc.j(s2aVar.a, 0L, j - j3);
        long j5 = s2aVar.b;
        long j6 = this.r;
        if (j6 == Long.MIN_VALUE) {
            j2 = Long.MAX_VALUE;
        } else {
            j2 = j6 - j;
        }
        long j7 = egc.j(j5, 0L, j2);
        if (j4 != s2aVar.a || j7 != s2aVar.b) {
            s2aVar = new s2a(j4, j7);
        }
        return this.a.i(j, s2aVar);
    }

    @Override
    public final void k() {
        wj2 wj2Var = this.s;
        if (wj2Var == null) {
            this.a.k();
            return;
        }
        throw wj2Var;
    }

    @Override
    public final long l(long j) {
        tj2[] tj2VarArr;
        this.d = -9223372036854775807L;
        for (tj2 tj2Var : this.c) {
            if (tj2Var != null) {
                tj2Var.c = false;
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
    public final void m(long j) {
        this.a.m(j);
    }

    @Override
    public final long o() {
        if (b()) {
            this.e = true;
            long j = this.d;
            this.d = -9223372036854775807L;
            this.h = j;
            long o = o();
            if (o != -9223372036854775807L) {
                return o;
            }
            return j;
        }
        long o2 = this.a.o();
        if (o2 != -9223372036854775807L) {
            long j2 = this.n;
            long j3 = this.r;
            long max = Math.max(o2, j2);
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
    public final void p(dw6 dw6Var, long j) {
        this.b = dw6Var;
        this.a.p(this, j);
    }

    @Override
    public final s5c q() {
        return this.a.q();
    }

    @Override
    public final boolean r(fd6 fd6Var) {
        return this.a.r(fd6Var);
    }

    @Override
    public final long s() {
        long s = this.a.s();
        if (s != Long.MIN_VALUE) {
            long j = this.r;
            if (j == Long.MIN_VALUE || s < j) {
                return s;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override
    public final void t(long j) {
        this.a.t(j);
    }
}

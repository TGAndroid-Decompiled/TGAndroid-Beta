package defpackage;
public final class tj2 implements bv6, av6 {
    public final bv6 a;
    public av6 b;
    public sj2[] c = new sj2[0];
    public long d;
    public boolean e;
    public boolean f;
    public long h;
    public long n;
    public long r;
    public vj2 s;

    public tj2(bv6 bv6Var, boolean z, long j, long j2, int i) {
        long j3;
        this.a = bv6Var;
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
    public final void a(bv6 bv6Var) {
        if (this.s != null) {
            return;
        }
        av6 av6Var = this.b;
        av6Var.getClass();
        av6Var.a(this);
    }

    public final boolean b() {
        if (this.d != -9223372036854775807L && !this.e) {
            return true;
        }
        return false;
    }

    @Override
    public final long c(defpackage.n74[] r18, boolean[] r19, defpackage.jv9[] r20, boolean[] r21, long r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tj2.c(n74[], boolean[], jv9[], boolean[], long):long");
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
    public final void f(vaa vaaVar) {
        bv6 bv6Var = (bv6) vaaVar;
        av6 av6Var = this.b;
        av6Var.getClass();
        av6Var.f(this);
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
    public final long j(long j, l1a l1aVar) {
        long j2;
        long j3 = this.n;
        if (j == j3) {
            return j3;
        }
        long j4 = xec.j(l1aVar.a, 0L, j - j3);
        long j5 = l1aVar.b;
        long j6 = this.r;
        if (j6 == Long.MIN_VALUE) {
            j2 = Long.MAX_VALUE;
        } else {
            j2 = j6 - j;
        }
        long j7 = xec.j(j5, 0L, j2);
        if (j4 != l1aVar.a || j7 != l1aVar.b) {
            l1aVar = new l1a(j4, j7);
        }
        return this.a.j(j, l1aVar);
    }

    @Override
    public final void l() {
        vj2 vj2Var = this.s;
        if (vj2Var == null) {
            this.a.l();
            return;
        }
        throw vj2Var;
    }

    @Override
    public final long m(long j) {
        sj2[] sj2VarArr;
        this.d = -9223372036854775807L;
        for (sj2 sj2Var : this.c) {
            if (sj2Var != null) {
                sj2Var.c = false;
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
    public final void q(av6 av6Var, long j) {
        this.b = av6Var;
        this.a.q(this, j);
    }

    @Override
    public final l4c r() {
        return this.a.r();
    }

    @Override
    public final boolean s(bc6 bc6Var) {
        return this.a.s(bc6Var);
    }

    @Override
    public final long t() {
        long t = this.a.t();
        if (t != Long.MIN_VALUE) {
            long j = this.r;
            if (j == Long.MIN_VALUE || t < j) {
                return t;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override
    public final void u(long j) {
        this.a.u(j);
    }
}

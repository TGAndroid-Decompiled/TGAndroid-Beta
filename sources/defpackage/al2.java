package defpackage;
public final class al2 implements ux6, tx6 {
    public final ux6 a;
    public tx6 b;
    public zk2[] c = new zk2[0];
    public long d;
    public boolean e;
    public boolean f;
    public long h;
    public long n;
    public long r;
    public cl2 s;

    public al2(ux6 ux6Var, boolean z, long j, long j2, int i) {
        long j3;
        this.a = ux6Var;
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
    public final void a(ux6 ux6Var) {
        if (this.s != null) {
            return;
        }
        tx6 tx6Var = this.b;
        tx6Var.getClass();
        tx6Var.a(this);
    }

    public final boolean b() {
        if (this.d != -9223372036854775807L && !this.e) {
            return true;
        }
        return false;
    }

    @Override
    public final long c(defpackage.f94[] r18, boolean[] r19, defpackage.ky9[] r20, boolean[] r21, long r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.al2.c(f94[], boolean[], ky9[], boolean[], long):long");
    }

    @Override
    public final void d() {
        this.f = true;
        this.a.d();
    }

    @Override
    public final long e() {
        long e = this.a.e();
        if (e != Long.MIN_VALUE) {
            long j = this.r;
            if (j == Long.MIN_VALUE || e < j) {
                return e;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override
    public final boolean f() {
        return this.a.f();
    }

    @Override
    public final long h(long j, l4a l4aVar) {
        long j2;
        long j3 = this.n;
        if (j == j3) {
            return j3;
        }
        long j4 = hic.j(l4aVar.a, 0L, j - j3);
        long j5 = l4aVar.b;
        long j6 = this.r;
        if (j6 == Long.MIN_VALUE) {
            j2 = Long.MAX_VALUE;
        } else {
            j2 = j6 - j;
        }
        long j7 = hic.j(j5, 0L, j2);
        if (j4 != l4aVar.a || j7 != l4aVar.b) {
            l4aVar = new l4a(j4, j7);
        }
        return this.a.h(j, l4aVar);
    }

    @Override
    public final void j() {
        cl2 cl2Var = this.s;
        if (cl2Var == null) {
            this.a.j();
            return;
        }
        throw cl2Var;
    }

    @Override
    public final long k(long j) {
        zk2[] zk2VarArr;
        this.d = -9223372036854775807L;
        for (zk2 zk2Var : this.c) {
            if (zk2Var != null) {
                zk2Var.c = false;
            }
        }
        long k = this.a.k(j);
        long j2 = this.n;
        long j3 = this.r;
        long max = Math.max(k, j2);
        if (j3 != Long.MIN_VALUE) {
            return Math.min(max, j3);
        }
        return max;
    }

    @Override
    public final void l(long j) {
        this.a.l(j);
    }

    @Override
    public final long n() {
        if (b()) {
            this.e = true;
            long j = this.d;
            this.d = -9223372036854775807L;
            this.h = j;
            long n = n();
            if (n != -9223372036854775807L) {
                return n;
            }
            return j;
        }
        long n2 = this.a.n();
        if (n2 != -9223372036854775807L) {
            long j2 = this.n;
            long j3 = this.r;
            long max = Math.max(n2, j2);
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
    public final void o(tx6 tx6Var, long j) {
        this.b = tx6Var;
        this.a.o(this, j);
    }

    @Override
    public final s7c q() {
        return this.a.q();
    }

    @Override
    public final boolean r(xe6 xe6Var) {
        return this.a.r(xe6Var);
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
    public final void t(vda vdaVar) {
        ux6 ux6Var = (ux6) vdaVar;
        tx6 tx6Var = this.b;
        tx6Var.getClass();
        tx6Var.t(this);
    }

    @Override
    public final void u(long j) {
        this.a.u(j);
    }
}

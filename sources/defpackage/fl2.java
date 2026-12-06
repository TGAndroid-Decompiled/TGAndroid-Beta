package defpackage;
public final class fl2 implements ly6, ky6 {
    public final ly6 a;
    public ky6 b;
    public el2[] c = new el2[0];
    public long d;
    public boolean e;
    public boolean f;
    public long h;
    public long n;
    public long r;
    public hl2 s;

    public fl2(ly6 ly6Var, boolean z, long j, long j2, int i) {
        long j3;
        this.a = ly6Var;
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
    public final void a(ly6 ly6Var) {
        if (this.s != null) {
            return;
        }
        ky6 ky6Var = this.b;
        ky6Var.getClass();
        ky6Var.a(this);
    }

    public final boolean b() {
        if (this.d != -9223372036854775807L && !this.e) {
            return true;
        }
        return false;
    }

    @Override
    public final long c(defpackage.j94[] r18, boolean[] r19, defpackage.c0a[] r20, boolean[] r21, long r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fl2.c(j94[], boolean[], c0a[], boolean[], long):long");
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
    public final long h(long j, d6a d6aVar) {
        long j2;
        long j3 = this.n;
        if (j == j3) {
            return j3;
        }
        long j4 = dkc.j(d6aVar.a, 0L, j - j3);
        long j5 = d6aVar.b;
        long j6 = this.r;
        if (j6 == Long.MIN_VALUE) {
            j2 = Long.MAX_VALUE;
        } else {
            j2 = j6 - j;
        }
        long j7 = dkc.j(j5, 0L, j2);
        if (j4 != d6aVar.a || j7 != d6aVar.b) {
            d6aVar = new d6a(j4, j7);
        }
        return this.a.h(j, d6aVar);
    }

    @Override
    public final void j() {
        hl2 hl2Var = this.s;
        if (hl2Var == null) {
            this.a.j();
            return;
        }
        throw hl2Var;
    }

    @Override
    public final long k(long j) {
        el2[] el2VarArr;
        this.d = -9223372036854775807L;
        for (el2 el2Var : this.c) {
            if (el2Var != null) {
                el2Var.c = false;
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
    public final void o(ky6 ky6Var, long j) {
        this.b = ky6Var;
        this.a.o(this, j);
    }

    @Override
    public final m9c p() {
        return this.a.p();
    }

    @Override
    public final void q(nfa nfaVar) {
        ly6 ly6Var = (ly6) nfaVar;
        ky6 ky6Var = this.b;
        ky6Var.getClass();
        ky6Var.q(this);
    }

    @Override
    public final boolean r(nf6 nf6Var) {
        return this.a.r(nf6Var);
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

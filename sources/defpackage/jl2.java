package defpackage;
public final class jl2 implements qz6, pz6 {
    public final qz6 a;
    public pz6 b;
    public il2[] c = new il2[0];
    public long d;
    public boolean e;
    public boolean f;
    public long h;
    public long n;
    public long r;
    public ll2 s;

    public jl2(qz6 qz6Var, boolean z, long j, long j2, int i) {
        long j3;
        this.a = qz6Var;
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
    public final void a(qz6 qz6Var) {
        if (this.s != null) {
            return;
        }
        pz6 pz6Var = this.b;
        pz6Var.getClass();
        pz6Var.a(this);
    }

    public final boolean b() {
        if (this.d != -9223372036854775807L && !this.e) {
            return true;
        }
        return false;
    }

    @Override
    public final long c(defpackage.n94[] r18, boolean[] r19, defpackage.x0a[] r20, boolean[] r21, long r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jl2.c(n94[], boolean[], x0a[], boolean[], long):long");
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
    public final long i(long j, x6a x6aVar) {
        long j2;
        long j3 = this.n;
        if (j == j3) {
            return j3;
        }
        long j4 = wkc.j(x6aVar.a, 0L, j - j3);
        long j5 = x6aVar.b;
        long j6 = this.r;
        if (j6 == Long.MIN_VALUE) {
            j2 = Long.MAX_VALUE;
        } else {
            j2 = j6 - j;
        }
        long j7 = wkc.j(j5, 0L, j2);
        if (j4 != x6aVar.a || j7 != x6aVar.b) {
            x6aVar = new x6a(j4, j7);
        }
        return this.a.i(j, x6aVar);
    }

    @Override
    public final void k() {
        ll2 ll2Var = this.s;
        if (ll2Var == null) {
            this.a.k();
            return;
        }
        throw ll2Var;
    }

    @Override
    public final long l(long j) {
        il2[] il2VarArr;
        this.d = -9223372036854775807L;
        for (il2 il2Var : this.c) {
            if (il2Var != null) {
                il2Var.c = false;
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
    public final void o(iga igaVar) {
        qz6 qz6Var = (qz6) igaVar;
        pz6 pz6Var = this.b;
        pz6Var.getClass();
        pz6Var.o(this);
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
    public final void q(pz6 pz6Var, long j) {
        this.b = pz6Var;
        this.a.q(this, j);
    }

    @Override
    public final gac r() {
        return this.a.r();
    }

    @Override
    public final boolean s(sg6 sg6Var) {
        return this.a.s(sg6Var);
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

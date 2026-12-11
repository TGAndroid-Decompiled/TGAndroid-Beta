package defpackage;
public final class jl2 implements ez6, dz6 {
    public final ez6 a;
    public dz6 b;
    public il2[] c = new il2[0];
    public long d;
    public boolean e;
    public boolean f;
    public long h;
    public long n;
    public long r;
    public ll2 s;

    public jl2(ez6 ez6Var, boolean z, long j, long j2, int i) {
        long j3;
        this.a = ez6Var;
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
    public final void a(ez6 ez6Var) {
        if (this.s != null) {
            return;
        }
        dz6 dz6Var = this.b;
        dz6Var.getClass();
        dz6Var.a(this);
    }

    public final boolean b() {
        if (this.d != -9223372036854775807L && !this.e) {
            return true;
        }
        return false;
    }

    @Override
    public final long c(defpackage.m94[] r18, boolean[] r19, defpackage.o0a[] r20, boolean[] r21, long r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jl2.c(m94[], boolean[], o0a[], boolean[], long):long");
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
    public final void f(aga agaVar) {
        ez6 ez6Var = (ez6) agaVar;
        dz6 dz6Var = this.b;
        dz6Var.getClass();
        dz6Var.f(this);
    }

    @Override
    public final boolean g() {
        return this.a.g();
    }

    @Override
    public final long i(long j, r6a r6aVar) {
        long j2;
        long j3 = this.n;
        if (j == j3) {
            return j3;
        }
        long j4 = nkc.j(r6aVar.a, 0L, j - j3);
        long j5 = r6aVar.b;
        long j6 = this.r;
        if (j6 == Long.MIN_VALUE) {
            j2 = Long.MAX_VALUE;
        } else {
            j2 = j6 - j;
        }
        long j7 = nkc.j(j5, 0L, j2);
        if (j4 != r6aVar.a || j7 != r6aVar.b) {
            r6aVar = new r6a(j4, j7);
        }
        return this.a.i(j, r6aVar);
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
    public final void p(dz6 dz6Var, long j) {
        this.b = dz6Var;
        this.a.p(this, j);
    }

    @Override
    public final aac q() {
        return this.a.q();
    }

    @Override
    public final boolean s(rg6 rg6Var) {
        return this.a.s(rg6Var);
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

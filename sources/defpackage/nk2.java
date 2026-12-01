package defpackage;
public final class nk2 implements cx6, bx6 {
    public final cx6 a;
    public bx6 b;
    public mk2[] c = new mk2[0];
    public long d;
    public boolean e;
    public boolean f;
    public long h;
    public long n;
    public long r;
    public pk2 s;

    public nk2(cx6 cx6Var, boolean z, long j, long j2, int i) {
        long j3;
        this.a = cx6Var;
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
    public final void a(cx6 cx6Var) {
        if (this.s != null) {
            return;
        }
        bx6 bx6Var = this.b;
        bx6Var.getClass();
        bx6Var.a(this);
    }

    public final boolean b() {
        if (this.d != -9223372036854775807L && !this.e) {
            return true;
        }
        return false;
    }

    @Override
    public final long c(defpackage.l84[] r18, boolean[] r19, defpackage.tx9[] r20, boolean[] r21, long r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nk2.c(l84[], boolean[], tx9[], boolean[], long):long");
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
    public final long h(long j, u3a u3aVar) {
        long j2;
        long j3 = this.n;
        if (j == j3) {
            return j3;
        }
        long j4 = jhc.j(u3aVar.a, 0L, j - j3);
        long j5 = u3aVar.b;
        long j6 = this.r;
        if (j6 == Long.MIN_VALUE) {
            j2 = Long.MAX_VALUE;
        } else {
            j2 = j6 - j;
        }
        long j7 = jhc.j(j5, 0L, j2);
        if (j4 != u3aVar.a || j7 != u3aVar.b) {
            u3aVar = new u3a(j4, j7);
        }
        return this.a.h(j, u3aVar);
    }

    @Override
    public final void j() {
        pk2 pk2Var = this.s;
        if (pk2Var == null) {
            this.a.j();
            return;
        }
        throw pk2Var;
    }

    @Override
    public final long k(long j) {
        mk2[] mk2VarArr;
        this.d = -9223372036854775807L;
        for (mk2 mk2Var : this.c) {
            if (mk2Var != null) {
                mk2Var.c = false;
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
    public final void o(bx6 bx6Var, long j) {
        this.b = bx6Var;
        this.a.o(this, j);
    }

    @Override
    public final x6c q() {
        return this.a.q();
    }

    @Override
    public final boolean r(de6 de6Var) {
        return this.a.r(de6Var);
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

    @Override
    public final void z(fda fdaVar) {
        cx6 cx6Var = (cx6) fdaVar;
        bx6 bx6Var = this.b;
        bx6Var.getClass();
        bx6Var.z(this);
    }
}

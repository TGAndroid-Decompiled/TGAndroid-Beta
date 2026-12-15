package defpackage;

import android.os.SystemClock;
import java.util.List;
public final class ko8 {
    public static final c67 u = new c67(new Object());
    public final l2c a;
    public final c67 b;
    public final long c;
    public final long d;
    public final int e;
    public final d94 f;
    public final boolean g;
    public final ecc h;
    public final ncc i;
    public final List j;
    public final c67 k;
    public final boolean l;
    public final int m;
    public final int n;
    public final lo8 o;
    public final boolean p;
    public volatile long q;
    public volatile long r;
    public volatile long s;
    public volatile long t;

    public ko8(l2c l2cVar, c67 c67Var, long j, long j2, int i, d94 d94Var, boolean z, ecc eccVar, ncc nccVar, List list, c67 c67Var2, boolean z2, int i2, int i3, lo8 lo8Var, long j3, long j4, long j5, long j6, boolean z3) {
        this.a = l2cVar;
        this.b = c67Var;
        this.c = j;
        this.d = j2;
        this.e = i;
        this.f = d94Var;
        this.g = z;
        this.h = eccVar;
        this.i = nccVar;
        this.j = list;
        this.k = c67Var2;
        this.l = z2;
        this.m = i2;
        this.n = i3;
        this.o = lo8Var;
        this.q = j3;
        this.r = j4;
        this.s = j5;
        this.t = j6;
        this.p = z3;
    }

    public static ko8 k(ncc nccVar) {
        h2c h2cVar = l2c.a;
        ecc eccVar = ecc.d;
        zu5 zu5Var = bv5.b;
        li9 li9Var = li9.e;
        lo8 lo8Var = lo8.d;
        c67 c67Var = u;
        return new ko8(h2cVar, c67Var, -9223372036854775807L, 0L, 1, null, false, eccVar, nccVar, li9Var, c67Var, false, 1, 0, lo8Var, 0L, 0L, 0L, 0L, false);
    }

    public final ko8 a() {
        return new ko8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, l(), SystemClock.elapsedRealtime(), this.p);
    }

    public final ko8 b(boolean z) {
        return new ko8(this.a, this.b, this.c, this.d, this.e, this.f, z, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final ko8 c(c67 c67Var) {
        return new ko8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, c67Var, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final ko8 d(c67 c67Var, long j, long j2, long j3, long j4, ecc eccVar, ncc nccVar, List list) {
        return new ko8(this.a, c67Var, j2, j3, this.e, this.f, this.g, eccVar, nccVar, list, this.k, this.l, this.m, this.n, this.o, this.q, j4, j, SystemClock.elapsedRealtime(), this.p);
    }

    public final ko8 e(int i, int i2, boolean z) {
        return new ko8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, z, i, i2, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final ko8 f(d94 d94Var) {
        return new ko8(this.a, this.b, this.c, this.d, this.e, d94Var, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final ko8 g(lo8 lo8Var) {
        return new ko8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, lo8Var, this.q, this.r, this.s, this.t, this.p);
    }

    public final ko8 h(int i) {
        return new ko8(this.a, this.b, this.c, this.d, i, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final ko8 i(boolean z) {
        return new ko8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, z);
    }

    public final ko8 j(l2c l2cVar) {
        return new ko8(l2cVar, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final long l() {
        long j;
        long j2;
        if (!m()) {
            return this.s;
        }
        do {
            j = this.t;
            j2 = this.s;
        } while (j != this.t);
        return smc.T(smc.i0(j2) + (((float) (SystemClock.elapsedRealtime() - j)) * this.o.a));
    }

    public final boolean m() {
        if (this.e == 3 && this.l && this.n == 0) {
            return true;
        }
        return false;
    }
}

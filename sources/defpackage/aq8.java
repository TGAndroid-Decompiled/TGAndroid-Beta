package defpackage;

import android.os.SystemClock;
import java.util.List;
public final class aq8 {
    public static final f77 u = new f77(new Object());
    public final y4c a;
    public final f77 b;
    public final long c;
    public final long d;
    public final int e;
    public final a94 f;
    public final boolean g;
    public final tec h;
    public final bs6 i;
    public final List j;
    public final f77 k;
    public final boolean l;
    public final int m;
    public final int n;
    public final bq8 o;
    public final boolean p;
    public volatile long q;
    public volatile long r;
    public volatile long s;
    public volatile long t;

    public aq8(y4c y4cVar, f77 f77Var, long j, long j2, int i, a94 a94Var, boolean z, tec tecVar, bs6 bs6Var, List list, f77 f77Var2, boolean z2, int i2, int i3, bq8 bq8Var, long j3, long j4, long j5, long j6, boolean z3) {
        this.a = y4cVar;
        this.b = f77Var;
        this.c = j;
        this.d = j2;
        this.e = i;
        this.f = a94Var;
        this.g = z;
        this.h = tecVar;
        this.i = bs6Var;
        this.j = list;
        this.k = f77Var2;
        this.l = z2;
        this.m = i2;
        this.n = i3;
        this.o = bq8Var;
        this.q = j3;
        this.r = j4;
        this.s = j5;
        this.t = j6;
        this.p = z3;
    }

    public static aq8 k(bs6 bs6Var) {
        u4c u4cVar = y4c.a;
        tec tecVar = tec.d;
        jv5 jv5Var = lv5.b;
        gk9 gk9Var = gk9.e;
        bq8 bq8Var = bq8.d;
        f77 f77Var = u;
        return new aq8(u4cVar, f77Var, -9223372036854775807L, 0L, 1, null, false, tecVar, bs6Var, gk9Var, f77Var, false, 1, 0, bq8Var, 0L, 0L, 0L, 0L, false);
    }

    public final aq8 a() {
        return new aq8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, l(), SystemClock.elapsedRealtime(), this.p);
    }

    public final aq8 b(boolean z) {
        return new aq8(this.a, this.b, this.c, this.d, this.e, this.f, z, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final aq8 c(f77 f77Var) {
        return new aq8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, f77Var, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final aq8 d(f77 f77Var, long j, long j2, long j3, long j4, tec tecVar, bs6 bs6Var, List list) {
        return new aq8(this.a, f77Var, j2, j3, this.e, this.f, this.g, tecVar, bs6Var, list, this.k, this.l, this.m, this.n, this.o, this.q, j4, j, SystemClock.elapsedRealtime(), this.p);
    }

    public final aq8 e(int i, int i2, boolean z) {
        return new aq8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, z, i, i2, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final aq8 f(a94 a94Var) {
        return new aq8(this.a, this.b, this.c, this.d, this.e, a94Var, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final aq8 g(bq8 bq8Var) {
        return new aq8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, bq8Var, this.q, this.r, this.s, this.t, this.p);
    }

    public final aq8 h(int i) {
        return new aq8(this.a, this.b, this.c, this.d, i, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final aq8 i(boolean z) {
        return new aq8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, z);
    }

    public final aq8 j(y4c y4cVar) {
        return new aq8(y4cVar, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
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
        return spc.T(spc.i0(j2) + (((float) (SystemClock.elapsedRealtime() - j)) * this.o.a));
    }

    public final boolean m() {
        if (this.e == 3 && this.l && this.n == 0) {
            return true;
        }
        return false;
    }
}

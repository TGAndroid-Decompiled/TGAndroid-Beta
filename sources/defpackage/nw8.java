package defpackage;

import android.os.SystemClock;
import java.util.List;
public final class nw8 {
    public static final fd7 u = new fd7(new Object());
    public final wcc a;
    public final fd7 b;
    public final long c;
    public final long d;
    public final int e;
    public final jd4 f;
    public final boolean g;
    public final smc h;
    public final dy6 i;
    public final List j;
    public final fd7 k;
    public final boolean l;
    public final int m;
    public final int n;
    public final ow8 o;
    public final boolean p;
    public volatile long q;
    public volatile long r;
    public volatile long s;
    public volatile long t;

    public nw8(wcc wccVar, fd7 fd7Var, long j, long j2, int i, jd4 jd4Var, boolean z, smc smcVar, dy6 dy6Var, List list, fd7 fd7Var2, boolean z2, int i2, int i3, ow8 ow8Var, long j3, long j4, long j5, long j6, boolean z3) {
        this.a = wccVar;
        this.b = fd7Var;
        this.c = j;
        this.d = j2;
        this.e = i;
        this.f = jd4Var;
        this.g = z;
        this.h = smcVar;
        this.i = dy6Var;
        this.j = list;
        this.k = fd7Var2;
        this.l = z2;
        this.m = i2;
        this.n = i3;
        this.o = ow8Var;
        this.q = j3;
        this.r = j4;
        this.s = j5;
        this.t = j6;
        this.p = z3;
    }

    public static nw8 k(dy6 dy6Var) {
        scc sccVar = wcc.a;
        smc smcVar = smc.d;
        bw4 bw4Var = b16.b;
        zq9 zq9Var = zq9.e;
        ow8 ow8Var = ow8.d;
        fd7 fd7Var = u;
        return new nw8(sccVar, fd7Var, -9223372036854775807L, 0L, 1, null, false, smcVar, dy6Var, zq9Var, fd7Var, false, 1, 0, ow8Var, 0L, 0L, 0L, 0L, false);
    }

    public final nw8 a() {
        return new nw8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, l(), SystemClock.elapsedRealtime(), this.p);
    }

    public final nw8 b(boolean z) {
        return new nw8(this.a, this.b, this.c, this.d, this.e, this.f, z, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final nw8 c(fd7 fd7Var) {
        return new nw8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, fd7Var, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final nw8 d(fd7 fd7Var, long j, long j2, long j3, long j4, smc smcVar, dy6 dy6Var, List list) {
        return new nw8(this.a, fd7Var, j2, j3, this.e, this.f, this.g, smcVar, dy6Var, list, this.k, this.l, this.m, this.n, this.o, this.q, j4, j, SystemClock.elapsedRealtime(), this.p);
    }

    public final nw8 e(int i, int i2, boolean z) {
        return new nw8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, z, i, i2, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final nw8 f(jd4 jd4Var) {
        return new nw8(this.a, this.b, this.c, this.d, this.e, jd4Var, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final nw8 g(ow8 ow8Var) {
        return new nw8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, ow8Var, this.q, this.r, this.s, this.t, this.p);
    }

    public final nw8 h(int i) {
        return new nw8(this.a, this.b, this.c, this.d, i, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final nw8 i(boolean z) {
        return new nw8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, z);
    }

    public final nw8 j(wcc wccVar) {
        return new nw8(wccVar, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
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
        return ayc.X(ayc.n0(j2) + (((float) (SystemClock.elapsedRealtime() - j)) * this.o.a));
    }

    public final boolean m() {
        if (this.e == 3 && this.l && this.n == 0) {
            return true;
        }
        return false;
    }
}

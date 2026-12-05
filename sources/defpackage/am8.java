package defpackage;

import android.os.SystemClock;
import java.util.List;
public final class am8 {
    public static final d47 u = new d47(new Object());
    public final nzb a;
    public final d47 b;
    public final long c;
    public final long d;
    public final int e;
    public final f84 f;
    public final boolean g;
    public final g9c h;
    public final p9c i;
    public final List j;
    public final d47 k;
    public final boolean l;
    public final int m;
    public final int n;
    public final bm8 o;
    public final boolean p;
    public volatile long q;
    public volatile long r;
    public volatile long s;
    public volatile long t;

    public am8(nzb nzbVar, d47 d47Var, long j, long j2, int i, f84 f84Var, boolean z, g9c g9cVar, p9c p9cVar, List list, d47 d47Var2, boolean z2, int i2, int i3, bm8 bm8Var, long j3, long j4, long j5, long j6, boolean z3) {
        this.a = nzbVar;
        this.b = d47Var;
        this.c = j;
        this.d = j2;
        this.e = i;
        this.f = f84Var;
        this.g = z;
        this.h = g9cVar;
        this.i = p9cVar;
        this.j = list;
        this.k = d47Var2;
        this.l = z2;
        this.m = i2;
        this.n = i3;
        this.o = bm8Var;
        this.q = j3;
        this.r = j4;
        this.s = j5;
        this.t = j6;
        this.p = z3;
    }

    public static am8 k(p9c p9cVar) {
        jzb jzbVar = nzb.a;
        g9c g9cVar = g9c.d;
        ps5 ps5Var = rs5.b;
        yf9 yf9Var = yf9.e;
        bm8 bm8Var = bm8.d;
        d47 d47Var = u;
        return new am8(jzbVar, d47Var, -9223372036854775807L, 0L, 1, null, false, g9cVar, p9cVar, yf9Var, d47Var, false, 1, 0, bm8Var, 0L, 0L, 0L, 0L, false);
    }

    public final am8 a() {
        return new am8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, l(), SystemClock.elapsedRealtime(), this.p);
    }

    public final am8 b(boolean z) {
        return new am8(this.a, this.b, this.c, this.d, this.e, this.f, z, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final am8 c(d47 d47Var) {
        return new am8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, d47Var, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final am8 d(d47 d47Var, long j, long j2, long j3, long j4, g9c g9cVar, p9c p9cVar, List list) {
        return new am8(this.a, d47Var, j2, j3, this.e, this.f, this.g, g9cVar, p9cVar, list, this.k, this.l, this.m, this.n, this.o, this.q, j4, j, SystemClock.elapsedRealtime(), this.p);
    }

    public final am8 e(int i, int i2, boolean z) {
        return new am8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, z, i, i2, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final am8 f(f84 f84Var) {
        return new am8(this.a, this.b, this.c, this.d, this.e, f84Var, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final am8 g(bm8 bm8Var) {
        return new am8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, bm8Var, this.q, this.r, this.s, this.t, this.p);
    }

    public final am8 h(int i) {
        return new am8(this.a, this.b, this.c, this.d, i, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final am8 i(boolean z) {
        return new am8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, z);
    }

    public final am8 j(nzb nzbVar) {
        return new am8(nzbVar, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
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
        return wjc.T(wjc.i0(j2) + (((float) (SystemClock.elapsedRealtime() - j)) * this.o.a));
    }

    public final boolean m() {
        if (this.e == 3 && this.l && this.n == 0) {
            return true;
        }
        return false;
    }
}

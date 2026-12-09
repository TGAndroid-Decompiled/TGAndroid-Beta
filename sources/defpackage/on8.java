package defpackage;

import android.os.SystemClock;
import java.util.List;
public final class on8 {
    public static final n57 u = new n57(new Object());
    public final o0c a;
    public final n57 b;
    public final long c;
    public final long d;
    public final int e;
    public final n84 f;
    public final boolean g;
    public final gac h;
    public final pac i;
    public final List j;
    public final n57 k;
    public final boolean l;
    public final int m;
    public final int n;
    public final pn8 o;
    public final boolean p;
    public volatile long q;
    public volatile long r;
    public volatile long s;
    public volatile long t;

    public on8(o0c o0cVar, n57 n57Var, long j, long j2, int i, n84 n84Var, boolean z, gac gacVar, pac pacVar, List list, n57 n57Var2, boolean z2, int i2, int i3, pn8 pn8Var, long j3, long j4, long j5, long j6, boolean z3) {
        this.a = o0cVar;
        this.b = n57Var;
        this.c = j;
        this.d = j2;
        this.e = i;
        this.f = n84Var;
        this.g = z;
        this.h = gacVar;
        this.i = pacVar;
        this.j = list;
        this.k = n57Var2;
        this.l = z2;
        this.m = i2;
        this.n = i3;
        this.o = pn8Var;
        this.q = j3;
        this.r = j4;
        this.s = j5;
        this.t = j6;
        this.p = z3;
    }

    public static on8 k(pac pacVar) {
        k0c k0cVar = o0c.a;
        gac gacVar = gac.d;
        au5 au5Var = cu5.b;
        mh9 mh9Var = mh9.e;
        pn8 pn8Var = pn8.d;
        n57 n57Var = u;
        return new on8(k0cVar, n57Var, -9223372036854775807L, 0L, 1, null, false, gacVar, pacVar, mh9Var, n57Var, false, 1, 0, pn8Var, 0L, 0L, 0L, 0L, false);
    }

    public final on8 a() {
        return new on8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, l(), SystemClock.elapsedRealtime(), this.p);
    }

    public final on8 b(boolean z) {
        return new on8(this.a, this.b, this.c, this.d, this.e, this.f, z, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final on8 c(n57 n57Var) {
        return new on8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, n57Var, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final on8 d(n57 n57Var, long j, long j2, long j3, long j4, gac gacVar, pac pacVar, List list) {
        return new on8(this.a, n57Var, j2, j3, this.e, this.f, this.g, gacVar, pacVar, list, this.k, this.l, this.m, this.n, this.o, this.q, j4, j, SystemClock.elapsedRealtime(), this.p);
    }

    public final on8 e(int i, int i2, boolean z) {
        return new on8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, z, i, i2, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final on8 f(n84 n84Var) {
        return new on8(this.a, this.b, this.c, this.d, this.e, n84Var, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final on8 g(pn8 pn8Var) {
        return new on8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, pn8Var, this.q, this.r, this.s, this.t, this.p);
    }

    public final on8 h(int i) {
        return new on8(this.a, this.b, this.c, this.d, i, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final on8 i(boolean z) {
        return new on8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, z);
    }

    public final on8 j(o0c o0cVar) {
        return new on8(o0cVar, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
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
        return wkc.T(wkc.i0(j2) + (((float) (SystemClock.elapsedRealtime() - j)) * this.o.a));
    }

    public final boolean m() {
        if (this.e == 3 && this.l && this.n == 0) {
            return true;
        }
        return false;
    }
}

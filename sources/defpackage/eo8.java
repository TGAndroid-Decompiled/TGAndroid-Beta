package defpackage;

import android.os.SystemClock;
import java.util.List;
public final class eo8 {
    public static final w57 u = new w57(new Object());
    public final a2c a;
    public final w57 b;
    public final long c;
    public final long d;
    public final int e;
    public final a94 f;
    public final boolean g;
    public final tbc h;
    public final ccc i;
    public final List j;
    public final w57 k;
    public final boolean l;
    public final int m;
    public final int n;
    public final fo8 o;
    public final boolean p;
    public volatile long q;
    public volatile long r;
    public volatile long s;
    public volatile long t;

    public eo8(a2c a2cVar, w57 w57Var, long j, long j2, int i, a94 a94Var, boolean z, tbc tbcVar, ccc cccVar, List list, w57 w57Var2, boolean z2, int i2, int i3, fo8 fo8Var, long j3, long j4, long j5, long j6, boolean z3) {
        this.a = a2cVar;
        this.b = w57Var;
        this.c = j;
        this.d = j2;
        this.e = i;
        this.f = a94Var;
        this.g = z;
        this.h = tbcVar;
        this.i = cccVar;
        this.j = list;
        this.k = w57Var2;
        this.l = z2;
        this.m = i2;
        this.n = i3;
        this.o = fo8Var;
        this.q = j3;
        this.r = j4;
        this.s = j5;
        this.t = j6;
        this.p = z3;
    }

    public static eo8 k(ccc cccVar) {
        w1c w1cVar = a2c.a;
        tbc tbcVar = tbc.d;
        uu5 uu5Var = wu5.b;
        fi9 fi9Var = fi9.e;
        fo8 fo8Var = fo8.d;
        w57 w57Var = u;
        return new eo8(w1cVar, w57Var, -9223372036854775807L, 0L, 1, null, false, tbcVar, cccVar, fi9Var, w57Var, false, 1, 0, fo8Var, 0L, 0L, 0L, 0L, false);
    }

    public final eo8 a() {
        return new eo8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, l(), SystemClock.elapsedRealtime(), this.p);
    }

    public final eo8 b(boolean z) {
        return new eo8(this.a, this.b, this.c, this.d, this.e, this.f, z, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final eo8 c(w57 w57Var) {
        return new eo8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, w57Var, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final eo8 d(w57 w57Var, long j, long j2, long j3, long j4, tbc tbcVar, ccc cccVar, List list) {
        return new eo8(this.a, w57Var, j2, j3, this.e, this.f, this.g, tbcVar, cccVar, list, this.k, this.l, this.m, this.n, this.o, this.q, j4, j, SystemClock.elapsedRealtime(), this.p);
    }

    public final eo8 e(int i, int i2, boolean z) {
        return new eo8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, z, i, i2, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final eo8 f(a94 a94Var) {
        return new eo8(this.a, this.b, this.c, this.d, this.e, a94Var, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final eo8 g(fo8 fo8Var) {
        return new eo8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, fo8Var, this.q, this.r, this.s, this.t, this.p);
    }

    public final eo8 h(int i) {
        return new eo8(this.a, this.b, this.c, this.d, i, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final eo8 i(boolean z) {
        return new eo8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, z);
    }

    public final eo8 j(a2c a2cVar) {
        return new eo8(a2cVar, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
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
        return gmc.T(gmc.i0(j2) + (((float) (SystemClock.elapsedRealtime() - j)) * this.o.a));
    }

    public final boolean m() {
        if (this.e == 3 && this.l && this.n == 0) {
            return true;
        }
        return false;
    }
}

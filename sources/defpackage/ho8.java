package defpackage;

import android.os.SystemClock;
import java.util.List;
public final class ho8 {
    public static final z57 u = new z57(new Object());
    public final h2c a;
    public final z57 b;
    public final long c;
    public final long d;
    public final int e;
    public final c94 f;
    public final boolean g;
    public final acc h;
    public final jcc i;
    public final List j;
    public final z57 k;
    public final boolean l;
    public final int m;
    public final int n;
    public final io8 o;
    public final boolean p;
    public volatile long q;
    public volatile long r;
    public volatile long s;
    public volatile long t;

    public ho8(h2c h2cVar, z57 z57Var, long j, long j2, int i, c94 c94Var, boolean z, acc accVar, jcc jccVar, List list, z57 z57Var2, boolean z2, int i2, int i3, io8 io8Var, long j3, long j4, long j5, long j6, boolean z3) {
        this.a = h2cVar;
        this.b = z57Var;
        this.c = j;
        this.d = j2;
        this.e = i;
        this.f = c94Var;
        this.g = z;
        this.h = accVar;
        this.i = jccVar;
        this.j = list;
        this.k = z57Var2;
        this.l = z2;
        this.m = i2;
        this.n = i3;
        this.o = io8Var;
        this.q = j3;
        this.r = j4;
        this.s = j5;
        this.t = j6;
        this.p = z3;
    }

    public static ho8 k(jcc jccVar) {
        d2c d2cVar = h2c.a;
        acc accVar = acc.d;
        wu5 wu5Var = yu5.b;
        ii9 ii9Var = ii9.e;
        io8 io8Var = io8.d;
        z57 z57Var = u;
        return new ho8(d2cVar, z57Var, -9223372036854775807L, 0L, 1, null, false, accVar, jccVar, ii9Var, z57Var, false, 1, 0, io8Var, 0L, 0L, 0L, 0L, false);
    }

    public final ho8 a() {
        return new ho8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, l(), SystemClock.elapsedRealtime(), this.p);
    }

    public final ho8 b(boolean z) {
        return new ho8(this.a, this.b, this.c, this.d, this.e, this.f, z, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final ho8 c(z57 z57Var) {
        return new ho8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, z57Var, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final ho8 d(z57 z57Var, long j, long j2, long j3, long j4, acc accVar, jcc jccVar, List list) {
        return new ho8(this.a, z57Var, j2, j3, this.e, this.f, this.g, accVar, jccVar, list, this.k, this.l, this.m, this.n, this.o, this.q, j4, j, SystemClock.elapsedRealtime(), this.p);
    }

    public final ho8 e(int i, int i2, boolean z) {
        return new ho8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, z, i, i2, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final ho8 f(c94 c94Var) {
        return new ho8(this.a, this.b, this.c, this.d, this.e, c94Var, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final ho8 g(io8 io8Var) {
        return new ho8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, io8Var, this.q, this.r, this.s, this.t, this.p);
    }

    public final ho8 h(int i) {
        return new ho8(this.a, this.b, this.c, this.d, i, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final ho8 i(boolean z) {
        return new ho8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, z);
    }

    public final ho8 j(h2c h2cVar) {
        return new ho8(h2cVar, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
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
        return nmc.T(nmc.i0(j2) + (((float) (SystemClock.elapsedRealtime() - j)) * this.o.a));
    }

    public final boolean m() {
        if (this.e == 3 && this.l && this.n == 0) {
            return true;
        }
        return false;
    }
}

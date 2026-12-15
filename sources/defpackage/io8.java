package defpackage;

import android.os.SystemClock;
import java.util.List;
public final class io8 {
    public static final a67 u = new a67(new Object());
    public final j2c a;
    public final a67 b;
    public final long c;
    public final long d;
    public final int e;
    public final d94 f;
    public final boolean g;
    public final ccc h;
    public final lcc i;
    public final List j;
    public final a67 k;
    public final boolean l;
    public final int m;
    public final int n;
    public final jo8 o;
    public final boolean p;
    public volatile long q;
    public volatile long r;
    public volatile long s;
    public volatile long t;

    public io8(j2c j2cVar, a67 a67Var, long j, long j2, int i, d94 d94Var, boolean z, ccc cccVar, lcc lccVar, List list, a67 a67Var2, boolean z2, int i2, int i3, jo8 jo8Var, long j3, long j4, long j5, long j6, boolean z3) {
        this.a = j2cVar;
        this.b = a67Var;
        this.c = j;
        this.d = j2;
        this.e = i;
        this.f = d94Var;
        this.g = z;
        this.h = cccVar;
        this.i = lccVar;
        this.j = list;
        this.k = a67Var2;
        this.l = z2;
        this.m = i2;
        this.n = i3;
        this.o = jo8Var;
        this.q = j3;
        this.r = j4;
        this.s = j5;
        this.t = j6;
        this.p = z3;
    }

    public static io8 k(lcc lccVar) {
        f2c f2cVar = j2c.a;
        ccc cccVar = ccc.d;
        xu5 xu5Var = zu5.b;
        ji9 ji9Var = ji9.e;
        jo8 jo8Var = jo8.d;
        a67 a67Var = u;
        return new io8(f2cVar, a67Var, -9223372036854775807L, 0L, 1, null, false, cccVar, lccVar, ji9Var, a67Var, false, 1, 0, jo8Var, 0L, 0L, 0L, 0L, false);
    }

    public final io8 a() {
        return new io8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, l(), SystemClock.elapsedRealtime(), this.p);
    }

    public final io8 b(boolean z) {
        return new io8(this.a, this.b, this.c, this.d, this.e, this.f, z, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final io8 c(a67 a67Var) {
        return new io8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, a67Var, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final io8 d(a67 a67Var, long j, long j2, long j3, long j4, ccc cccVar, lcc lccVar, List list) {
        return new io8(this.a, a67Var, j2, j3, this.e, this.f, this.g, cccVar, lccVar, list, this.k, this.l, this.m, this.n, this.o, this.q, j4, j, SystemClock.elapsedRealtime(), this.p);
    }

    public final io8 e(int i, int i2, boolean z) {
        return new io8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, z, i, i2, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final io8 f(d94 d94Var) {
        return new io8(this.a, this.b, this.c, this.d, this.e, d94Var, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final io8 g(jo8 jo8Var) {
        return new io8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, jo8Var, this.q, this.r, this.s, this.t, this.p);
    }

    public final io8 h(int i) {
        return new io8(this.a, this.b, this.c, this.d, i, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final io8 i(boolean z) {
        return new io8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, z);
    }

    public final io8 j(j2c j2cVar) {
        return new io8(j2cVar, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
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
        return pmc.T(pmc.i0(j2) + (((float) (SystemClock.elapsedRealtime() - j)) * this.o.a));
    }

    public final boolean m() {
        if (this.e == 3 && this.l && this.n == 0) {
            return true;
        }
        return false;
    }
}

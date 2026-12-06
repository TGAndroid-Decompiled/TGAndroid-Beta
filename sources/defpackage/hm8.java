package defpackage;

import android.os.SystemClock;
import java.util.List;
public final class hm8 {
    public static final j47 u = new j47(new Object());
    public final uzb a;
    public final j47 b;
    public final long c;
    public final long d;
    public final int e;
    public final j84 f;
    public final boolean g;
    public final m9c h;
    public final v9c i;
    public final List j;
    public final j47 k;
    public final boolean l;
    public final int m;
    public final int n;
    public final im8 o;
    public final boolean p;
    public volatile long q;
    public volatile long r;
    public volatile long s;
    public volatile long t;

    public hm8(uzb uzbVar, j47 j47Var, long j, long j2, int i, j84 j84Var, boolean z, m9c m9cVar, v9c v9cVar, List list, j47 j47Var2, boolean z2, int i2, int i3, im8 im8Var, long j3, long j4, long j5, long j6, boolean z3) {
        this.a = uzbVar;
        this.b = j47Var;
        this.c = j;
        this.d = j2;
        this.e = i;
        this.f = j84Var;
        this.g = z;
        this.h = m9cVar;
        this.i = v9cVar;
        this.j = list;
        this.k = j47Var2;
        this.l = z2;
        this.m = i2;
        this.n = i3;
        this.o = im8Var;
        this.q = j3;
        this.r = j4;
        this.s = j5;
        this.t = j6;
        this.p = z3;
    }

    public static hm8 k(v9c v9cVar) {
        qzb qzbVar = uzb.a;
        m9c m9cVar = m9c.d;
        ws5 ws5Var = ys5.b;
        ig9 ig9Var = ig9.e;
        im8 im8Var = im8.d;
        j47 j47Var = u;
        return new hm8(qzbVar, j47Var, -9223372036854775807L, 0L, 1, null, false, m9cVar, v9cVar, ig9Var, j47Var, false, 1, 0, im8Var, 0L, 0L, 0L, 0L, false);
    }

    public final hm8 a() {
        return new hm8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, l(), SystemClock.elapsedRealtime(), this.p);
    }

    public final hm8 b(boolean z) {
        return new hm8(this.a, this.b, this.c, this.d, this.e, this.f, z, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final hm8 c(j47 j47Var) {
        return new hm8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, j47Var, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final hm8 d(j47 j47Var, long j, long j2, long j3, long j4, m9c m9cVar, v9c v9cVar, List list) {
        return new hm8(this.a, j47Var, j2, j3, this.e, this.f, this.g, m9cVar, v9cVar, list, this.k, this.l, this.m, this.n, this.o, this.q, j4, j, SystemClock.elapsedRealtime(), this.p);
    }

    public final hm8 e(int i, int i2, boolean z) {
        return new hm8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, z, i, i2, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final hm8 f(j84 j84Var) {
        return new hm8(this.a, this.b, this.c, this.d, this.e, j84Var, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final hm8 g(im8 im8Var) {
        return new hm8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, im8Var, this.q, this.r, this.s, this.t, this.p);
    }

    public final hm8 h(int i) {
        return new hm8(this.a, this.b, this.c, this.d, i, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final hm8 i(boolean z) {
        return new hm8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, z);
    }

    public final hm8 j(uzb uzbVar) {
        return new hm8(uzbVar, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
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
        return dkc.T(dkc.i0(j2) + (((float) (SystemClock.elapsedRealtime() - j)) * this.o.a));
    }

    public final boolean m() {
        if (this.e == 3 && this.l && this.n == 0) {
            return true;
        }
        return false;
    }
}

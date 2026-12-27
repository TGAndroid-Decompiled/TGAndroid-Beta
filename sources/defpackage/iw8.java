package defpackage;

import android.os.SystemClock;
import java.util.List;
public final class iw8 {
    public static final xc7 u = new xc7(new Object());
    public final awd a;
    public final xc7 b;
    public final long c;
    public final long d;
    public final int e;
    public final cd4 f;
    public final boolean g;
    public final w5e h;
    public final wx6 i;
    public final List j;
    public final xc7 k;
    public final boolean l;
    public final int m;
    public final int n;
    public final jw8 o;
    public final boolean p;
    public volatile long q;
    public volatile long r;
    public volatile long s;
    public volatile long t;

    public iw8(awd awdVar, xc7 xc7Var, long j, long j2, int i, cd4 cd4Var, boolean z, w5e w5eVar, wx6 wx6Var, List list, xc7 xc7Var2, boolean z2, int i2, int i3, jw8 jw8Var, long j3, long j4, long j5, long j6, boolean z3) {
        this.a = awdVar;
        this.b = xc7Var;
        this.c = j;
        this.d = j2;
        this.e = i;
        this.f = cd4Var;
        this.g = z;
        this.h = w5eVar;
        this.i = wx6Var;
        this.j = list;
        this.k = xc7Var2;
        this.l = z2;
        this.m = i2;
        this.n = i3;
        this.o = jw8Var;
        this.q = j3;
        this.r = j4;
        this.s = j5;
        this.t = j6;
        this.p = z3;
    }

    public static iw8 k(wx6 wx6Var) {
        wvd wvdVar = awd.a;
        w5e w5eVar = w5e.d;
        vv4 vv4Var = t06.b;
        tq9 tq9Var = tq9.e;
        jw8 jw8Var = jw8.d;
        xc7 xc7Var = u;
        return new iw8(wvdVar, xc7Var, -9223372036854775807L, 0L, 1, null, false, w5eVar, wx6Var, tq9Var, xc7Var, false, 1, 0, jw8Var, 0L, 0L, 0L, 0L, false);
    }

    public final iw8 a() {
        return new iw8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, l(), SystemClock.elapsedRealtime(), this.p);
    }

    public final iw8 b(boolean z) {
        return new iw8(this.a, this.b, this.c, this.d, this.e, this.f, z, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final iw8 c(xc7 xc7Var) {
        return new iw8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, xc7Var, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final iw8 d(xc7 xc7Var, long j, long j2, long j3, long j4, w5e w5eVar, wx6 wx6Var, List list) {
        return new iw8(this.a, xc7Var, j2, j3, this.e, this.f, this.g, w5eVar, wx6Var, list, this.k, this.l, this.m, this.n, this.o, this.q, j4, j, SystemClock.elapsedRealtime(), this.p);
    }

    public final iw8 e(int i, int i2, boolean z) {
        return new iw8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, z, i, i2, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final iw8 f(cd4 cd4Var) {
        return new iw8(this.a, this.b, this.c, this.d, this.e, cd4Var, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final iw8 g(jw8 jw8Var) {
        return new iw8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, jw8Var, this.q, this.r, this.s, this.t, this.p);
    }

    public final iw8 h(int i) {
        return new iw8(this.a, this.b, this.c, this.d, i, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final iw8 i(boolean z) {
        return new iw8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, z);
    }

    public final iw8 j(awd awdVar) {
        return new iw8(awdVar, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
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
        return ghe.X(ghe.n0(j2) + (((float) (SystemClock.elapsedRealtime() - j)) * this.o.a));
    }

    public final boolean m() {
        if (this.e == 3 && this.l && this.n == 0) {
            return true;
        }
        return false;
    }
}

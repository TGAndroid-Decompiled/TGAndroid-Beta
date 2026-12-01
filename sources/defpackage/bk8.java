package defpackage;

import android.os.SystemClock;
import java.util.List;
public final class bk8 {
    public static final z27 u = new z27(new Object());
    public final cxb a;
    public final z27 b;
    public final long c;
    public final long d;
    public final int e;
    public final l74 f;
    public final boolean g;
    public final x6c h;
    public final g7c i;
    public final List j;
    public final z27 k;
    public final boolean l;
    public final int m;
    public final int n;
    public final ck8 o;
    public final boolean p;
    public volatile long q;
    public volatile long r;
    public volatile long s;
    public volatile long t;

    public bk8(cxb cxbVar, z27 z27Var, long j, long j2, int i, l74 l74Var, boolean z, x6c x6cVar, g7c g7cVar, List list, z27 z27Var2, boolean z2, int i2, int i3, ck8 ck8Var, long j3, long j4, long j5, long j6, boolean z3) {
        this.a = cxbVar;
        this.b = z27Var;
        this.c = j;
        this.d = j2;
        this.e = i;
        this.f = l74Var;
        this.g = z;
        this.h = x6cVar;
        this.i = g7cVar;
        this.j = list;
        this.k = z27Var2;
        this.l = z2;
        this.m = i2;
        this.n = i3;
        this.o = ck8Var;
        this.q = j3;
        this.r = j4;
        this.s = j5;
        this.t = j6;
        this.p = z3;
    }

    public static bk8 k(g7c g7cVar) {
        ywb ywbVar = cxb.a;
        x6c x6cVar = x6c.d;
        nr5 nr5Var = pr5.b;
        ce9 ce9Var = ce9.e;
        ck8 ck8Var = ck8.d;
        z27 z27Var = u;
        return new bk8(ywbVar, z27Var, -9223372036854775807L, 0L, 1, null, false, x6cVar, g7cVar, ce9Var, z27Var, false, 1, 0, ck8Var, 0L, 0L, 0L, 0L, false);
    }

    public final bk8 a() {
        return new bk8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, l(), SystemClock.elapsedRealtime(), this.p);
    }

    public final bk8 b(boolean z) {
        return new bk8(this.a, this.b, this.c, this.d, this.e, this.f, z, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final bk8 c(z27 z27Var) {
        return new bk8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, z27Var, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final bk8 d(z27 z27Var, long j, long j2, long j3, long j4, x6c x6cVar, g7c g7cVar, List list) {
        return new bk8(this.a, z27Var, j2, j3, this.e, this.f, this.g, x6cVar, g7cVar, list, this.k, this.l, this.m, this.n, this.o, this.q, j4, j, SystemClock.elapsedRealtime(), this.p);
    }

    public final bk8 e(int i, int i2, boolean z) {
        return new bk8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, z, i, i2, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final bk8 f(l74 l74Var) {
        return new bk8(this.a, this.b, this.c, this.d, this.e, l74Var, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final bk8 g(ck8 ck8Var) {
        return new bk8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, ck8Var, this.q, this.r, this.s, this.t, this.p);
    }

    public final bk8 h(int i) {
        return new bk8(this.a, this.b, this.c, this.d, i, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final bk8 i(boolean z) {
        return new bk8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, z);
    }

    public final bk8 j(cxb cxbVar) {
        return new bk8(cxbVar, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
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
        return jhc.T(jhc.i0(j2) + (((float) (SystemClock.elapsedRealtime() - j)) * this.o.a));
    }

    public final boolean m() {
        if (this.e == 3 && this.l && this.n == 0) {
            return true;
        }
        return false;
    }
}

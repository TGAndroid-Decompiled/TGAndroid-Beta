package defpackage;

import android.os.SystemClock;
import java.util.List;
public final class tk8 {
    public static final t37 u = new t37(new Object());
    public final wxb a;
    public final t37 b;
    public final long c;
    public final long d;
    public final int e;
    public final g84 f;
    public final boolean g;
    public final s7c h;
    public final b8c i;
    public final List j;
    public final t37 k;
    public final boolean l;
    public final int m;
    public final int n;
    public final uk8 o;
    public final boolean p;
    public volatile long q;
    public volatile long r;
    public volatile long s;
    public volatile long t;

    public tk8(wxb wxbVar, t37 t37Var, long j, long j2, int i, g84 g84Var, boolean z, s7c s7cVar, b8c b8cVar, List list, t37 t37Var2, boolean z2, int i2, int i3, uk8 uk8Var, long j3, long j4, long j5, long j6, boolean z3) {
        this.a = wxbVar;
        this.b = t37Var;
        this.c = j;
        this.d = j2;
        this.e = i;
        this.f = g84Var;
        this.g = z;
        this.h = s7cVar;
        this.i = b8cVar;
        this.j = list;
        this.k = t37Var2;
        this.l = z2;
        this.m = i2;
        this.n = i3;
        this.o = uk8Var;
        this.q = j3;
        this.r = j4;
        this.s = j5;
        this.t = j6;
        this.p = z3;
    }

    public static tk8 k(b8c b8cVar) {
        sxb sxbVar = wxb.a;
        s7c s7cVar = s7c.d;
        is5 is5Var = ks5.b;
        te9 te9Var = te9.e;
        uk8 uk8Var = uk8.d;
        t37 t37Var = u;
        return new tk8(sxbVar, t37Var, -9223372036854775807L, 0L, 1, null, false, s7cVar, b8cVar, te9Var, t37Var, false, 1, 0, uk8Var, 0L, 0L, 0L, 0L, false);
    }

    public final tk8 a() {
        return new tk8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, l(), SystemClock.elapsedRealtime(), this.p);
    }

    public final tk8 b(boolean z) {
        return new tk8(this.a, this.b, this.c, this.d, this.e, this.f, z, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final tk8 c(t37 t37Var) {
        return new tk8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, t37Var, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final tk8 d(t37 t37Var, long j, long j2, long j3, long j4, s7c s7cVar, b8c b8cVar, List list) {
        return new tk8(this.a, t37Var, j2, j3, this.e, this.f, this.g, s7cVar, b8cVar, list, this.k, this.l, this.m, this.n, this.o, this.q, j4, j, SystemClock.elapsedRealtime(), this.p);
    }

    public final tk8 e(int i, int i2, boolean z) {
        return new tk8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, z, i, i2, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final tk8 f(g84 g84Var) {
        return new tk8(this.a, this.b, this.c, this.d, this.e, g84Var, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final tk8 g(uk8 uk8Var) {
        return new tk8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, uk8Var, this.q, this.r, this.s, this.t, this.p);
    }

    public final tk8 h(int i) {
        return new tk8(this.a, this.b, this.c, this.d, i, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final tk8 i(boolean z) {
        return new tk8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, z);
    }

    public final tk8 j(wxb wxbVar) {
        return new tk8(wxbVar, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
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
        return hic.T(hic.i0(j2) + (((float) (SystemClock.elapsedRealtime() - j)) * this.o.a));
    }

    public final boolean m() {
        if (this.e == 3 && this.l && this.n == 0) {
            return true;
        }
        return false;
    }
}

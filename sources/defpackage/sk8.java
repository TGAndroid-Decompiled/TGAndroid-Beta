package defpackage;

import android.os.SystemClock;
import java.util.List;
public final class sk8 {
    public static final r37 u = new r37(new Object());
    public final wxb a;
    public final r37 b;
    public final long c;
    public final long d;
    public final int e;
    public final f84 f;
    public final boolean g;
    public final r7c h;
    public final a8c i;
    public final List j;
    public final r37 k;
    public final boolean l;
    public final int m;
    public final int n;
    public final tk8 o;
    public final boolean p;
    public volatile long q;
    public volatile long r;
    public volatile long s;
    public volatile long t;

    public sk8(wxb wxbVar, r37 r37Var, long j, long j2, int i, f84 f84Var, boolean z, r7c r7cVar, a8c a8cVar, List list, r37 r37Var2, boolean z2, int i2, int i3, tk8 tk8Var, long j3, long j4, long j5, long j6, boolean z3) {
        this.a = wxbVar;
        this.b = r37Var;
        this.c = j;
        this.d = j2;
        this.e = i;
        this.f = f84Var;
        this.g = z;
        this.h = r7cVar;
        this.i = a8cVar;
        this.j = list;
        this.k = r37Var2;
        this.l = z2;
        this.m = i2;
        this.n = i3;
        this.o = tk8Var;
        this.q = j3;
        this.r = j4;
        this.s = j5;
        this.t = j6;
        this.p = z3;
    }

    public static sk8 k(a8c a8cVar) {
        sxb sxbVar = wxb.a;
        r7c r7cVar = r7c.d;
        gs5 gs5Var = is5.b;
        se9 se9Var = se9.e;
        tk8 tk8Var = tk8.d;
        r37 r37Var = u;
        return new sk8(sxbVar, r37Var, -9223372036854775807L, 0L, 1, null, false, r7cVar, a8cVar, se9Var, r37Var, false, 1, 0, tk8Var, 0L, 0L, 0L, 0L, false);
    }

    public final sk8 a() {
        return new sk8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, l(), SystemClock.elapsedRealtime(), this.p);
    }

    public final sk8 b(boolean z) {
        return new sk8(this.a, this.b, this.c, this.d, this.e, this.f, z, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final sk8 c(r37 r37Var) {
        return new sk8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, r37Var, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final sk8 d(r37 r37Var, long j, long j2, long j3, long j4, r7c r7cVar, a8c a8cVar, List list) {
        return new sk8(this.a, r37Var, j2, j3, this.e, this.f, this.g, r7cVar, a8cVar, list, this.k, this.l, this.m, this.n, this.o, this.q, j4, j, SystemClock.elapsedRealtime(), this.p);
    }

    public final sk8 e(int i, int i2, boolean z) {
        return new sk8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, z, i, i2, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final sk8 f(f84 f84Var) {
        return new sk8(this.a, this.b, this.c, this.d, this.e, f84Var, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final sk8 g(tk8 tk8Var) {
        return new sk8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, tk8Var, this.q, this.r, this.s, this.t, this.p);
    }

    public final sk8 h(int i) {
        return new sk8(this.a, this.b, this.c, this.d, i, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final sk8 i(boolean z) {
        return new sk8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, z);
    }

    public final sk8 j(wxb wxbVar) {
        return new sk8(wxbVar, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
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
        return gic.T(gic.i0(j2) + (((float) (SystemClock.elapsedRealtime() - j)) * this.o.a));
    }

    public final boolean m() {
        if (this.e == 3 && this.l && this.n == 0) {
            return true;
        }
        return false;
    }
}

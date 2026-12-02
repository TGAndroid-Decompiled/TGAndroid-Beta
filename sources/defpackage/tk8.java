package defpackage;

import android.os.SystemClock;
import java.util.List;
public final class tk8 {
    public static final s37 u = new s37(new Object());
    public final xxb a;
    public final s37 b;
    public final long c;
    public final long d;
    public final int e;
    public final f84 f;
    public final boolean g;
    public final s7c h;
    public final b8c i;
    public final List j;
    public final s37 k;
    public final boolean l;
    public final int m;
    public final int n;
    public final uk8 o;
    public final boolean p;
    public volatile long q;
    public volatile long r;
    public volatile long s;
    public volatile long t;

    public tk8(xxb xxbVar, s37 s37Var, long j, long j2, int i, f84 f84Var, boolean z, s7c s7cVar, b8c b8cVar, List list, s37 s37Var2, boolean z2, int i2, int i3, uk8 uk8Var, long j3, long j4, long j5, long j6, boolean z3) {
        this.a = xxbVar;
        this.b = s37Var;
        this.c = j;
        this.d = j2;
        this.e = i;
        this.f = f84Var;
        this.g = z;
        this.h = s7cVar;
        this.i = b8cVar;
        this.j = list;
        this.k = s37Var2;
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
        txb txbVar = xxb.a;
        s7c s7cVar = s7c.d;
        hs5 hs5Var = js5.b;
        te9 te9Var = te9.e;
        uk8 uk8Var = uk8.d;
        s37 s37Var = u;
        return new tk8(txbVar, s37Var, -9223372036854775807L, 0L, 1, null, false, s7cVar, b8cVar, te9Var, s37Var, false, 1, 0, uk8Var, 0L, 0L, 0L, 0L, false);
    }

    public final tk8 a() {
        return new tk8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, l(), SystemClock.elapsedRealtime(), this.p);
    }

    public final tk8 b(boolean z) {
        return new tk8(this.a, this.b, this.c, this.d, this.e, this.f, z, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final tk8 c(s37 s37Var) {
        return new tk8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, s37Var, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final tk8 d(s37 s37Var, long j, long j2, long j3, long j4, s7c s7cVar, b8c b8cVar, List list) {
        return new tk8(this.a, s37Var, j2, j3, this.e, this.f, this.g, s7cVar, b8cVar, list, this.k, this.l, this.m, this.n, this.o, this.q, j4, j, SystemClock.elapsedRealtime(), this.p);
    }

    public final tk8 e(int i, int i2, boolean z) {
        return new tk8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, z, i, i2, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final tk8 f(f84 f84Var) {
        return new tk8(this.a, this.b, this.c, this.d, this.e, f84Var, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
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

    public final tk8 j(xxb xxbVar) {
        return new tk8(xxbVar, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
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

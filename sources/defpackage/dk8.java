package defpackage;

import android.os.SystemClock;
import java.util.List;
public final class dk8 {
    public static final y27 u = new y27(new Object());
    public final exb a;
    public final y27 b;
    public final long c;
    public final long d;
    public final int e;
    public final k74 f;
    public final boolean g;
    public final z6c h;
    public final i7c i;
    public final List j;
    public final y27 k;
    public final boolean l;
    public final int m;
    public final int n;
    public final ek8 o;
    public final boolean p;
    public volatile long q;
    public volatile long r;
    public volatile long s;
    public volatile long t;

    public dk8(exb exbVar, y27 y27Var, long j, long j2, int i, k74 k74Var, boolean z, z6c z6cVar, i7c i7cVar, List list, y27 y27Var2, boolean z2, int i2, int i3, ek8 ek8Var, long j3, long j4, long j5, long j6, boolean z3) {
        this.a = exbVar;
        this.b = y27Var;
        this.c = j;
        this.d = j2;
        this.e = i;
        this.f = k74Var;
        this.g = z;
        this.h = z6cVar;
        this.i = i7cVar;
        this.j = list;
        this.k = y27Var2;
        this.l = z2;
        this.m = i2;
        this.n = i3;
        this.o = ek8Var;
        this.q = j3;
        this.r = j4;
        this.s = j5;
        this.t = j6;
        this.p = z3;
    }

    public static dk8 k(i7c i7cVar) {
        axb axbVar = exb.a;
        z6c z6cVar = z6c.d;
        mr5 mr5Var = or5.b;
        de9 de9Var = de9.e;
        ek8 ek8Var = ek8.d;
        y27 y27Var = u;
        return new dk8(axbVar, y27Var, -9223372036854775807L, 0L, 1, null, false, z6cVar, i7cVar, de9Var, y27Var, false, 1, 0, ek8Var, 0L, 0L, 0L, 0L, false);
    }

    public final dk8 a() {
        return new dk8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, l(), SystemClock.elapsedRealtime(), this.p);
    }

    public final dk8 b(boolean z) {
        return new dk8(this.a, this.b, this.c, this.d, this.e, this.f, z, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final dk8 c(y27 y27Var) {
        return new dk8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, y27Var, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final dk8 d(y27 y27Var, long j, long j2, long j3, long j4, z6c z6cVar, i7c i7cVar, List list) {
        return new dk8(this.a, y27Var, j2, j3, this.e, this.f, this.g, z6cVar, i7cVar, list, this.k, this.l, this.m, this.n, this.o, this.q, j4, j, SystemClock.elapsedRealtime(), this.p);
    }

    public final dk8 e(int i, int i2, boolean z) {
        return new dk8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, z, i, i2, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final dk8 f(k74 k74Var) {
        return new dk8(this.a, this.b, this.c, this.d, this.e, k74Var, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final dk8 g(ek8 ek8Var) {
        return new dk8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, ek8Var, this.q, this.r, this.s, this.t, this.p);
    }

    public final dk8 h(int i) {
        return new dk8(this.a, this.b, this.c, this.d, i, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final dk8 i(boolean z) {
        return new dk8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, z);
    }

    public final dk8 j(exb exbVar) {
        return new dk8(exbVar, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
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
        return mhc.T(mhc.i0(j2) + (((float) (SystemClock.elapsedRealtime() - j)) * this.o.a));
    }

    public final boolean m() {
        if (this.e == 3 && this.l && this.n == 0) {
            return true;
        }
        return false;
    }
}

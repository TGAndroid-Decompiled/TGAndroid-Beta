package defpackage;

import android.os.SystemClock;
import java.util.List;
public final class av8 {
    public static final sb7 u = new sb7(new Object());
    public final uac a;
    public final sb7 b;
    public final long c;
    public final long d;
    public final int e;
    public final dc4 f;
    public final boolean g;
    public final okc h;
    public final sw6 i;
    public final List j;
    public final sb7 k;
    public final boolean l;
    public final int m;
    public final int n;
    public final bv8 o;
    public final boolean p;
    public volatile long q;
    public volatile long r;
    public volatile long s;
    public volatile long t;

    public av8(uac uacVar, sb7 sb7Var, long j, long j2, int i, dc4 dc4Var, boolean z, okc okcVar, sw6 sw6Var, List list, sb7 sb7Var2, boolean z2, int i2, int i3, bv8 bv8Var, long j3, long j4, long j5, long j6, boolean z3) {
        this.a = uacVar;
        this.b = sb7Var;
        this.c = j;
        this.d = j2;
        this.e = i;
        this.f = dc4Var;
        this.g = z;
        this.h = okcVar;
        this.i = sw6Var;
        this.j = list;
        this.k = sb7Var2;
        this.l = z2;
        this.m = i2;
        this.n = i3;
        this.o = bv8Var;
        this.q = j3;
        this.r = j4;
        this.s = j5;
        this.t = j6;
        this.p = z3;
    }

    public static av8 k(sw6 sw6Var) {
        qac qacVar = uac.a;
        okc okcVar = okc.d;
        xu4 xu4Var = uz5.b;
        hp9 hp9Var = hp9.e;
        bv8 bv8Var = bv8.d;
        sb7 sb7Var = u;
        return new av8(qacVar, sb7Var, -9223372036854775807L, 0L, 1, null, false, okcVar, sw6Var, hp9Var, sb7Var, false, 1, 0, bv8Var, 0L, 0L, 0L, 0L, false);
    }

    public final av8 a() {
        return new av8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, l(), SystemClock.elapsedRealtime(), this.p);
    }

    public final av8 b(boolean z) {
        return new av8(this.a, this.b, this.c, this.d, this.e, this.f, z, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final av8 c(sb7 sb7Var) {
        return new av8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, sb7Var, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final av8 d(sb7 sb7Var, long j, long j2, long j3, long j4, okc okcVar, sw6 sw6Var, List list) {
        return new av8(this.a, sb7Var, j2, j3, this.e, this.f, this.g, okcVar, sw6Var, list, this.k, this.l, this.m, this.n, this.o, this.q, j4, j, SystemClock.elapsedRealtime(), this.p);
    }

    public final av8 e(int i, int i2, boolean z) {
        return new av8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, z, i, i2, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final av8 f(dc4 dc4Var) {
        return new av8(this.a, this.b, this.c, this.d, this.e, dc4Var, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final av8 g(bv8 bv8Var) {
        return new av8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, bv8Var, this.q, this.r, this.s, this.t, this.p);
    }

    public final av8 h(int i) {
        return new av8(this.a, this.b, this.c, this.d, i, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final av8 i(boolean z) {
        return new av8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, z);
    }

    public final av8 j(uac uacVar) {
        return new av8(uacVar, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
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
        return ovc.X(ovc.n0(j2) + (((float) (SystemClock.elapsedRealtime() - j)) * this.o.a));
    }

    public final boolean m() {
        if (this.e == 3 && this.l && this.n == 0) {
            return true;
        }
        return false;
    }
}

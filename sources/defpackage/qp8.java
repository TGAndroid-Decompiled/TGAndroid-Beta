package defpackage;

import android.os.SystemClock;
import java.util.List;
public final class qp8 {
    public static final h77 u = new h77(new Object());
    public final dqe a;
    public final h77 b;
    public final long c;
    public final long d;
    public final int e;
    public final o94 f;
    public final boolean g;
    public final b0f h;
    public final fs6 i;
    public final List j;
    public final h77 k;
    public final boolean l;
    public final int m;
    public final int n;
    public final rp8 o;
    public final boolean p;
    public volatile long q;
    public volatile long r;
    public volatile long s;
    public volatile long t;

    public qp8(dqe dqeVar, h77 h77Var, long j, long j2, int i, o94 o94Var, boolean z, b0f b0fVar, fs6 fs6Var, List list, h77 h77Var2, boolean z2, int i2, int i3, rp8 rp8Var, long j3, long j4, long j5, long j6, boolean z3) {
        this.a = dqeVar;
        this.b = h77Var;
        this.c = j;
        this.d = j2;
        this.e = i;
        this.f = o94Var;
        this.g = z;
        this.h = b0fVar;
        this.i = fs6Var;
        this.j = list;
        this.k = h77Var2;
        this.l = z2;
        this.m = i2;
        this.n = i3;
        this.o = rp8Var;
        this.q = j3;
        this.r = j4;
        this.s = j5;
        this.t = j6;
        this.p = z3;
    }

    public static qp8 k(fs6 fs6Var) {
        zpe zpeVar = dqe.a;
        b0f b0fVar = b0f.d;
        yr4 yr4Var = fv5.b;
        gj9 gj9Var = gj9.e;
        rp8 rp8Var = rp8.d;
        h77 h77Var = u;
        return new qp8(zpeVar, h77Var, -9223372036854775807L, 0L, 1, null, false, b0fVar, fs6Var, gj9Var, h77Var, false, 1, 0, rp8Var, 0L, 0L, 0L, 0L, false);
    }

    public final qp8 a() {
        return new qp8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, l(), SystemClock.elapsedRealtime(), this.p);
    }

    public final qp8 b(boolean z) {
        return new qp8(this.a, this.b, this.c, this.d, this.e, this.f, z, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final qp8 c(h77 h77Var) {
        return new qp8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, h77Var, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final qp8 d(h77 h77Var, long j, long j2, long j3, long j4, b0f b0fVar, fs6 fs6Var, List list) {
        return new qp8(this.a, h77Var, j2, j3, this.e, this.f, this.g, b0fVar, fs6Var, list, this.k, this.l, this.m, this.n, this.o, this.q, j4, j, SystemClock.elapsedRealtime(), this.p);
    }

    public final qp8 e(int i, int i2, boolean z) {
        return new qp8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, z, i, i2, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final qp8 f(o94 o94Var) {
        return new qp8(this.a, this.b, this.c, this.d, this.e, o94Var, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final qp8 g(rp8 rp8Var) {
        return new qp8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, rp8Var, this.q, this.r, this.s, this.t, this.p);
    }

    public final qp8 h(int i) {
        return new qp8(this.a, this.b, this.c, this.d, i, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final qp8 i(boolean z) {
        return new qp8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, z);
    }

    public final qp8 j(dqe dqeVar) {
        return new qp8(dqeVar, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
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
        return lbf.X(lbf.n0(j2) + (((float) (SystemClock.elapsedRealtime() - j)) * this.o.a));
    }

    public final boolean m() {
        if (this.e == 3 && this.l && this.n == 0) {
            return true;
        }
        return false;
    }
}

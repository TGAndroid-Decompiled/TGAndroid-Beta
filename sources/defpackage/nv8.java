package defpackage;

import android.os.SystemClock;
import java.util.List;
public final class nv8 {
    public static final qc7 u = new qc7(new Object());
    public final lbc a;
    public final qc7 b;
    public final long c;
    public final long d;
    public final int e;
    public final hd4 f;
    public final boolean g;
    public final ilc h;
    public final rlc i;
    public final List j;
    public final qc7 k;
    public final boolean l;
    public final int m;
    public final int n;
    public final ov8 o;
    public final boolean p;
    public volatile long q;
    public volatile long r;
    public volatile long s;
    public volatile long t;

    public nv8(lbc lbcVar, qc7 qc7Var, long j, long j2, int i, hd4 hd4Var, boolean z, ilc ilcVar, rlc rlcVar, List list, qc7 qc7Var2, boolean z2, int i2, int i3, ov8 ov8Var, long j3, long j4, long j5, long j6, boolean z3) {
        this.a = lbcVar;
        this.b = qc7Var;
        this.c = j;
        this.d = j2;
        this.e = i;
        this.f = hd4Var;
        this.g = z;
        this.h = ilcVar;
        this.i = rlcVar;
        this.j = list;
        this.k = qc7Var2;
        this.l = z2;
        this.m = i2;
        this.n = i3;
        this.o = ov8Var;
        this.q = j3;
        this.r = j4;
        this.s = j5;
        this.t = j6;
        this.p = z3;
    }

    public static nv8 k(rlc rlcVar) {
        hbc hbcVar = lbc.a;
        ilc ilcVar = ilc.d;
        zv4 zv4Var = x06.b;
        zp9 zp9Var = zp9.e;
        ov8 ov8Var = ov8.d;
        qc7 qc7Var = u;
        return new nv8(hbcVar, qc7Var, -9223372036854775807L, 0L, 1, null, false, ilcVar, rlcVar, zp9Var, qc7Var, false, 1, 0, ov8Var, 0L, 0L, 0L, 0L, false);
    }

    public final nv8 a() {
        return new nv8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, l(), SystemClock.elapsedRealtime(), this.p);
    }

    public final nv8 b(boolean z) {
        return new nv8(this.a, this.b, this.c, this.d, this.e, this.f, z, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final nv8 c(qc7 qc7Var) {
        return new nv8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, qc7Var, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final nv8 d(qc7 qc7Var, long j, long j2, long j3, long j4, ilc ilcVar, rlc rlcVar, List list) {
        return new nv8(this.a, qc7Var, j2, j3, this.e, this.f, this.g, ilcVar, rlcVar, list, this.k, this.l, this.m, this.n, this.o, this.q, j4, j, SystemClock.elapsedRealtime(), this.p);
    }

    public final nv8 e(int i, int i2, boolean z) {
        return new nv8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, z, i, i2, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final nv8 f(hd4 hd4Var) {
        return new nv8(this.a, this.b, this.c, this.d, this.e, hd4Var, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final nv8 g(ov8 ov8Var) {
        return new nv8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, ov8Var, this.q, this.r, this.s, this.t, this.p);
    }

    public final nv8 h(int i) {
        return new nv8(this.a, this.b, this.c, this.d, i, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final nv8 i(boolean z) {
        return new nv8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, z);
    }

    public final nv8 j(lbc lbcVar) {
        return new nv8(lbcVar, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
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
        return swc.X(swc.n0(j2) + (((float) (SystemClock.elapsedRealtime() - j)) * this.o.a));
    }

    public final boolean m() {
        if (this.e == 3 && this.l && this.n == 0) {
            return true;
        }
        return false;
    }
}

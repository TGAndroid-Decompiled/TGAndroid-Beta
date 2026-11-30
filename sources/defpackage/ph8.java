package defpackage;

import android.os.SystemClock;
import java.util.List;
public final class ph8 {
    public static final z07 u = new z07(new Object());
    public final qub a;
    public final z07 b;
    public final long c;
    public final long d;
    public final int e;
    public final n64 f;
    public final boolean g;
    public final l4c h;
    public final u4c i;
    public final List j;
    public final z07 k;
    public final boolean l;
    public final int m;
    public final int n;
    public final qh8 o;
    public final boolean p;
    public volatile long q;
    public volatile long r;
    public volatile long s;
    public volatile long t;

    public ph8(qub qubVar, z07 z07Var, long j, long j2, int i, n64 n64Var, boolean z, l4c l4cVar, u4c u4cVar, List list, z07 z07Var2, boolean z2, int i2, int i3, qh8 qh8Var, long j3, long j4, long j5, long j6, boolean z3) {
        this.a = qubVar;
        this.b = z07Var;
        this.c = j;
        this.d = j2;
        this.e = i;
        this.f = n64Var;
        this.g = z;
        this.h = l4cVar;
        this.i = u4cVar;
        this.j = list;
        this.k = z07Var2;
        this.l = z2;
        this.m = i2;
        this.n = i3;
        this.o = qh8Var;
        this.q = j3;
        this.r = j4;
        this.s = j5;
        this.t = j6;
        this.p = z3;
    }

    public static ph8 k(u4c u4cVar) {
        mub mubVar = qub.a;
        l4c l4cVar = l4c.d;
        mp5 mp5Var = op5.b;
        rb9 rb9Var = rb9.e;
        qh8 qh8Var = qh8.d;
        z07 z07Var = u;
        return new ph8(mubVar, z07Var, -9223372036854775807L, 0L, 1, null, false, l4cVar, u4cVar, rb9Var, z07Var, false, 1, 0, qh8Var, 0L, 0L, 0L, 0L, false);
    }

    public final ph8 a() {
        return new ph8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, l(), SystemClock.elapsedRealtime(), this.p);
    }

    public final ph8 b(boolean z) {
        return new ph8(this.a, this.b, this.c, this.d, this.e, this.f, z, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final ph8 c(z07 z07Var) {
        return new ph8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, z07Var, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final ph8 d(z07 z07Var, long j, long j2, long j3, long j4, l4c l4cVar, u4c u4cVar, List list) {
        return new ph8(this.a, z07Var, j2, j3, this.e, this.f, this.g, l4cVar, u4cVar, list, this.k, this.l, this.m, this.n, this.o, this.q, j4, j, SystemClock.elapsedRealtime(), this.p);
    }

    public final ph8 e(int i, int i2, boolean z) {
        return new ph8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, z, i, i2, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final ph8 f(n64 n64Var) {
        return new ph8(this.a, this.b, this.c, this.d, this.e, n64Var, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final ph8 g(qh8 qh8Var) {
        return new ph8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, qh8Var, this.q, this.r, this.s, this.t, this.p);
    }

    public final ph8 h(int i) {
        return new ph8(this.a, this.b, this.c, this.d, i, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final ph8 i(boolean z) {
        return new ph8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, z);
    }

    public final ph8 j(qub qubVar) {
        return new ph8(qubVar, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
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
        return xec.T(xec.i0(j2) + (((float) (SystemClock.elapsedRealtime() - j)) * this.o.a));
    }

    public final boolean m() {
        if (this.e == 3 && this.l && this.n == 0) {
            return true;
        }
        return false;
    }
}

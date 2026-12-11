package defpackage;

import android.os.SystemClock;
import java.util.List;
public final class en8 {
    public static final b57 u = new b57(new Object());
    public final j0c a;
    public final b57 b;
    public final long c;
    public final long d;
    public final int e;
    public final m84 f;
    public final boolean g;
    public final aac h;
    public final jac i;
    public final List j;
    public final b57 k;
    public final boolean l;
    public final int m;
    public final int n;
    public final fn8 o;
    public final boolean p;
    public volatile long q;
    public volatile long r;
    public volatile long s;
    public volatile long t;

    public en8(j0c j0cVar, b57 b57Var, long j, long j2, int i, m84 m84Var, boolean z, aac aacVar, jac jacVar, List list, b57 b57Var2, boolean z2, int i2, int i3, fn8 fn8Var, long j3, long j4, long j5, long j6, boolean z3) {
        this.a = j0cVar;
        this.b = b57Var;
        this.c = j;
        this.d = j2;
        this.e = i;
        this.f = m84Var;
        this.g = z;
        this.h = aacVar;
        this.i = jacVar;
        this.j = list;
        this.k = b57Var2;
        this.l = z2;
        this.m = i2;
        this.n = i3;
        this.o = fn8Var;
        this.q = j3;
        this.r = j4;
        this.s = j5;
        this.t = j6;
        this.p = z3;
    }

    public static en8 k(jac jacVar) {
        f0c f0cVar = j0c.a;
        aac aacVar = aac.d;
        zt5 zt5Var = bu5.b;
        dh9 dh9Var = dh9.e;
        fn8 fn8Var = fn8.d;
        b57 b57Var = u;
        return new en8(f0cVar, b57Var, -9223372036854775807L, 0L, 1, null, false, aacVar, jacVar, dh9Var, b57Var, false, 1, 0, fn8Var, 0L, 0L, 0L, 0L, false);
    }

    public final en8 a() {
        return new en8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, l(), SystemClock.elapsedRealtime(), this.p);
    }

    public final en8 b(boolean z) {
        return new en8(this.a, this.b, this.c, this.d, this.e, this.f, z, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final en8 c(b57 b57Var) {
        return new en8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, b57Var, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final en8 d(b57 b57Var, long j, long j2, long j3, long j4, aac aacVar, jac jacVar, List list) {
        return new en8(this.a, b57Var, j2, j3, this.e, this.f, this.g, aacVar, jacVar, list, this.k, this.l, this.m, this.n, this.o, this.q, j4, j, SystemClock.elapsedRealtime(), this.p);
    }

    public final en8 e(int i, int i2, boolean z) {
        return new en8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, z, i, i2, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final en8 f(m84 m84Var) {
        return new en8(this.a, this.b, this.c, this.d, this.e, m84Var, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final en8 g(fn8 fn8Var) {
        return new en8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, fn8Var, this.q, this.r, this.s, this.t, this.p);
    }

    public final en8 h(int i) {
        return new en8(this.a, this.b, this.c, this.d, i, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final en8 i(boolean z) {
        return new en8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, z);
    }

    public final en8 j(j0c j0cVar) {
        return new en8(j0cVar, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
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
        return nkc.T(nkc.i0(j2) + (((float) (SystemClock.elapsedRealtime() - j)) * this.o.a));
    }

    public final boolean m() {
        if (this.e == 3 && this.l && this.n == 0) {
            return true;
        }
        return false;
    }
}

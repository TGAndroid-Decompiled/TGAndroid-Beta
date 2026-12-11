package defpackage;

import android.net.Uri;
public final class mua extends j0c {
    public static final Object r = new Object();
    public final long e;
    public final long f;
    public final long g = -9223372036854775807L;
    public final long h;
    public final long i;
    public final long j;
    public final long k;
    public final boolean l;
    public final boolean m;
    public final boolean n;
    public final wff o;
    public final my6 p;
    public final gy6 q;

    static {
        zx6 zx6Var = new zx6();
        zx6Var.a = "SinglePeriodTimeline";
        zx6Var.b = Uri.EMPTY;
        zx6Var.a();
    }

    public mua(long j, long j2, long j3, long j4, long j5, long j6, boolean z, boolean z2, boolean z3, wff wffVar, my6 my6Var, gy6 gy6Var) {
        this.e = j;
        this.f = j2;
        this.h = j3;
        this.i = j4;
        this.j = j5;
        this.k = j6;
        this.l = z;
        this.m = z2;
        this.n = z3;
        this.o = wffVar;
        my6Var.getClass();
        this.p = my6Var;
        this.q = gy6Var;
    }

    @Override
    public final int b(Object obj) {
        if (r != obj) {
            return -1;
        }
        return 0;
    }

    @Override
    public final g0c f(int i, g0c g0cVar, boolean z) {
        Object obj;
        g5f.j(i, 1);
        if (z) {
            obj = r;
        } else {
            obj = null;
        }
        Object obj2 = obj;
        ga gaVar = ga.c;
        g0cVar.h(null, obj2, 0, this.h, -this.j, false);
        return g0cVar;
    }

    @Override
    public final int h() {
        return 1;
    }

    @Override
    public final Object l(int i) {
        g5f.j(i, 1);
        return r;
    }

    @Override
    public final defpackage.i0c m(int r25, defpackage.i0c r26, long r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mua.m(int, i0c, long):i0c");
    }

    @Override
    public final int o() {
        return 1;
    }
}

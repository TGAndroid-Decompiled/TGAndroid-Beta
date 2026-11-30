package defpackage;

import android.net.Uri;
public final class soa extends qub {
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
    public final w9f o;
    public final ju6 p;
    public final du6 q;

    static {
        wt6 wt6Var = new wt6();
        wt6Var.a = "SinglePeriodTimeline";
        wt6Var.b = Uri.EMPTY;
        wt6Var.a();
    }

    public soa(long j, long j2, long j3, long j4, long j5, long j6, boolean z, boolean z2, boolean z3, w9f w9fVar, ju6 ju6Var, du6 du6Var) {
        this.e = j;
        this.f = j2;
        this.h = j3;
        this.i = j4;
        this.j = j5;
        this.k = j6;
        this.l = z;
        this.m = z2;
        this.n = z3;
        this.o = w9fVar;
        ju6Var.getClass();
        this.p = ju6Var;
        this.q = du6Var;
    }

    @Override
    public final int b(Object obj) {
        if (r != obj) {
            return -1;
        }
        return 0;
    }

    @Override
    public final nub f(int i, nub nubVar, boolean z) {
        Object obj;
        yye.j(i, 1);
        if (z) {
            obj = r;
        } else {
            obj = null;
        }
        Object obj2 = obj;
        da daVar = da.c;
        nubVar.h(null, obj2, 0, this.h, -this.j, false);
        return nubVar;
    }

    @Override
    public final int h() {
        return 1;
    }

    @Override
    public final Object l(int i) {
        yye.j(i, 1);
        return r;
    }

    @Override
    public final defpackage.pub m(int r25, defpackage.pub r26, long r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.soa.m(int, pub, long):pub");
    }

    @Override
    public final int o() {
        return 1;
    }
}

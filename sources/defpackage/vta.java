package defpackage;

import android.net.Uri;
public final class vta extends uzb {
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
    public final lff o;
    public final tx6 p;
    public final nx6 q;

    static {
        gx6 gx6Var = new gx6();
        gx6Var.a = "SinglePeriodTimeline";
        gx6Var.b = Uri.EMPTY;
        gx6Var.a();
    }

    public vta(long j, long j2, long j3, long j4, long j5, long j6, boolean z, boolean z2, boolean z3, lff lffVar, tx6 tx6Var, nx6 nx6Var) {
        this.e = j;
        this.f = j2;
        this.h = j3;
        this.i = j4;
        this.j = j5;
        this.k = j6;
        this.l = z;
        this.m = z2;
        this.n = z3;
        this.o = lffVar;
        tx6Var.getClass();
        this.p = tx6Var;
        this.q = nx6Var;
    }

    @Override
    public final int b(Object obj) {
        if (r != obj) {
            return -1;
        }
        return 0;
    }

    @Override
    public final rzb f(int i, rzb rzbVar, boolean z) {
        Object obj;
        u4f.j(i, 1);
        if (z) {
            obj = r;
        } else {
            obj = null;
        }
        Object obj2 = obj;
        ga gaVar = ga.c;
        rzbVar.h(null, obj2, 0, this.h, -this.j, false);
        return rzbVar;
    }

    @Override
    public final int h() {
        return 1;
    }

    @Override
    public final Object l(int i) {
        u4f.j(i, 1);
        return r;
    }

    @Override
    public final defpackage.tzb m(int r25, defpackage.tzb r26, long r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vta.m(int, tzb, long):tzb");
    }

    @Override
    public final int o() {
        return 1;
    }
}

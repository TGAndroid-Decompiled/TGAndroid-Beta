package defpackage;

import android.net.Uri;
public final class apa extends cvb {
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
    public final iaf o;
    public final dv6 p;
    public final xu6 q;

    static {
        qu6 qu6Var = new qu6();
        qu6Var.a = "SinglePeriodTimeline";
        qu6Var.b = Uri.EMPTY;
        qu6Var.a();
    }

    public apa(long j, long j2, long j3, long j4, long j5, long j6, boolean z, boolean z2, boolean z3, iaf iafVar, dv6 dv6Var, xu6 xu6Var) {
        this.e = j;
        this.f = j2;
        this.h = j3;
        this.i = j4;
        this.j = j5;
        this.k = j6;
        this.l = z;
        this.m = z2;
        this.n = z3;
        this.o = iafVar;
        dv6Var.getClass();
        this.p = dv6Var;
        this.q = xu6Var;
    }

    @Override
    public final int b(Object obj) {
        if (r != obj) {
            return -1;
        }
        return 0;
    }

    @Override
    public final zub f(int i, zub zubVar, boolean z) {
        Object obj;
        kze.j(i, 1);
        if (z) {
            obj = r;
        } else {
            obj = null;
        }
        Object obj2 = obj;
        ea eaVar = ea.c;
        zubVar.h(null, obj2, 0, this.h, -this.j, false);
        return zubVar;
    }

    @Override
    public final int h() {
        return 1;
    }

    @Override
    public final Object l(int i) {
        kze.j(i, 1);
        return r;
    }

    @Override
    public final defpackage.bvb m(int r25, defpackage.bvb r26, long r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.apa.m(int, bvb, long):bvb");
    }

    @Override
    public final int o() {
        return 1;
    }
}

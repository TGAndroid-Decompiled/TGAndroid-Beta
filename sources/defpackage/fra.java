package defpackage;

import android.net.Uri;
public final class fra extends cxb {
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
    public final qcf o;
    public final jw6 p;
    public final dw6 q;

    static {
        wv6 wv6Var = new wv6();
        wv6Var.a = "SinglePeriodTimeline";
        wv6Var.b = Uri.EMPTY;
        wv6Var.a();
    }

    public fra(long j, long j2, long j3, long j4, long j5, long j6, boolean z, boolean z2, boolean z3, qcf qcfVar, jw6 jw6Var, dw6 dw6Var) {
        this.e = j;
        this.f = j2;
        this.h = j3;
        this.i = j4;
        this.j = j5;
        this.k = j6;
        this.l = z;
        this.m = z2;
        this.n = z3;
        this.o = qcfVar;
        jw6Var.getClass();
        this.p = jw6Var;
        this.q = dw6Var;
    }

    @Override
    public final int b(Object obj) {
        if (r != obj) {
            return -1;
        }
        return 0;
    }

    @Override
    public final zwb f(int i, zwb zwbVar, boolean z) {
        Object obj;
        x1f.j(i, 1);
        if (z) {
            obj = r;
        } else {
            obj = null;
        }
        Object obj2 = obj;
        da daVar = da.c;
        zwbVar.h(null, obj2, 0, this.h, -this.j, false);
        return zwbVar;
    }

    @Override
    public final int h() {
        return 1;
    }

    @Override
    public final Object l(int i) {
        x1f.j(i, 1);
        return r;
    }

    @Override
    public final defpackage.bxb m(int r25, defpackage.bxb r26, long r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fra.m(int, bxb, long):bxb");
    }

    @Override
    public final int o() {
        return 1;
    }
}

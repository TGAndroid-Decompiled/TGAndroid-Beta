package defpackage;

import android.net.Uri;
public final class l5b extends awd {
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
    public final bbh o;
    public final l67 p;
    public final f67 q;

    static {
        y57 y57Var = new y57();
        y57Var.b = "SinglePeriodTimeline";
        y57Var.e = Uri.EMPTY;
        y57Var.a();
    }

    public l5b(long j, long j2, long j3, long j4, long j5, long j6, boolean z, boolean z2, boolean z3, bbh bbhVar, l67 l67Var, f67 f67Var) {
        this.e = j;
        this.f = j2;
        this.h = j3;
        this.i = j4;
        this.j = j5;
        this.k = j6;
        this.l = z;
        this.m = z2;
        this.n = z3;
        this.o = bbhVar;
        l67Var.getClass();
        this.p = l67Var;
        this.q = f67Var;
    }

    @Override
    public final int b(Object obj) {
        if (r != obj) {
            return -1;
        }
        return 0;
    }

    @Override
    public final xvd f(int i, xvd xvdVar, boolean z) {
        Object obj;
        i4h.j(i, 1);
        if (z) {
            obj = r;
        } else {
            obj = null;
        }
        Object obj2 = obj;
        ha haVar = ha.c;
        xvdVar.h(null, obj2, 0, this.h, -this.j, false);
        return xvdVar;
    }

    @Override
    public final int h() {
        return 1;
    }

    @Override
    public final Object l(int i) {
        i4h.j(i, 1);
        return r;
    }

    @Override
    public final defpackage.zvd m(int r25, defpackage.zvd r26, long r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l5b.m(int, zvd, long):zvd");
    }

    @Override
    public final int o() {
        return 1;
    }
}

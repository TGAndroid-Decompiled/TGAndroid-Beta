package defpackage;

import android.net.Uri;
public final class t4b extends lbc {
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
    public final mqf o;
    public final d67 p;
    public final x57 q;

    static {
        q57 q57Var = new q57();
        q57Var.b = "SinglePeriodTimeline";
        q57Var.e = Uri.EMPTY;
        q57Var.a();
    }

    public t4b(long j, long j2, long j3, long j4, long j5, long j6, boolean z, boolean z2, boolean z3, mqf mqfVar, d67 d67Var, x57 x57Var) {
        this.e = j;
        this.f = j2;
        this.h = j3;
        this.i = j4;
        this.j = j5;
        this.k = j6;
        this.l = z;
        this.m = z2;
        this.n = z3;
        this.o = mqfVar;
        d67Var.getClass();
        this.p = d67Var;
        this.q = x57Var;
    }

    @Override
    public final int b(Object obj) {
        if (r != obj) {
            return -1;
        }
        return 0;
    }

    @Override
    public final ibc f(int i, ibc ibcVar, boolean z) {
        Object obj;
        tjf.j(i, 1);
        if (z) {
            obj = r;
        } else {
            obj = null;
        }
        Object obj2 = obj;
        ha haVar = ha.c;
        ibcVar.h(null, obj2, 0, this.h, -this.j, false);
        return ibcVar;
    }

    @Override
    public final int h() {
        return 1;
    }

    @Override
    public final Object l(int i) {
        tjf.j(i, 1);
        return r;
    }

    @Override
    public final defpackage.kbc m(int r25, defpackage.kbc r26, long r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t4b.m(int, kbc, long):kbc");
    }

    @Override
    public final int o() {
        return 1;
    }
}

package defpackage;

import android.net.Uri;
public final class gra extends exb {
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
    public final rcf o;
    public final iw6 p;
    public final cw6 q;

    static {
        vv6 vv6Var = new vv6();
        vv6Var.a = "SinglePeriodTimeline";
        vv6Var.b = Uri.EMPTY;
        vv6Var.a();
    }

    public gra(long j, long j2, long j3, long j4, long j5, long j6, boolean z, boolean z2, boolean z3, rcf rcfVar, iw6 iw6Var, cw6 cw6Var) {
        this.e = j;
        this.f = j2;
        this.h = j3;
        this.i = j4;
        this.j = j5;
        this.k = j6;
        this.l = z;
        this.m = z2;
        this.n = z3;
        this.o = rcfVar;
        iw6Var.getClass();
        this.p = iw6Var;
        this.q = cw6Var;
    }

    @Override
    public final int b(Object obj) {
        if (r != obj) {
            return -1;
        }
        return 0;
    }

    @Override
    public final bxb f(int i, bxb bxbVar, boolean z) {
        Object obj;
        y1f.j(i, 1);
        if (z) {
            obj = r;
        } else {
            obj = null;
        }
        Object obj2 = obj;
        da daVar = da.c;
        bxbVar.h(null, obj2, 0, this.h, -this.j, false);
        return bxbVar;
    }

    @Override
    public final int h() {
        return 1;
    }

    @Override
    public final Object l(int i) {
        y1f.j(i, 1);
        return r;
    }

    @Override
    public final defpackage.dxb m(int r25, defpackage.dxb r26, long r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gra.m(int, dxb, long):dxb");
    }

    @Override
    public final int o() {
        return 1;
    }
}

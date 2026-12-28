package defpackage;

import android.net.Uri;
public final class kua extends cne {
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
    public final egi o;
    public final nz6 p;
    public final hz6 q;

    static {
        az6 az6Var = new az6();
        az6Var.b = "SinglePeriodTimeline";
        az6Var.e = Uri.EMPTY;
        az6Var.a();
    }

    public kua(long j, long j2, long j3, long j4, long j5, long j6, boolean z, boolean z2, boolean z3, egi egiVar, nz6 nz6Var, hz6 hz6Var) {
        this.e = j;
        this.f = j2;
        this.h = j3;
        this.i = j4;
        this.j = j5;
        this.k = j6;
        this.l = z;
        this.m = z2;
        this.n = z3;
        this.o = egiVar;
        nz6Var.getClass();
        this.p = nz6Var;
        this.q = hz6Var;
    }

    @Override
    public final int b(Object obj) {
        if (r != obj) {
            return -1;
        }
        return 0;
    }

    @Override
    public final zme f(int i, zme zmeVar, boolean z) {
        Object obj;
        evh.j(i, 1);
        if (z) {
            obj = r;
        } else {
            obj = null;
        }
        Object obj2 = obj;
        fa faVar = fa.c;
        zmeVar.h(null, obj2, 0, this.h, -this.j, false);
        return zmeVar;
    }

    @Override
    public final int h() {
        return 1;
    }

    @Override
    public final Object l(int i) {
        evh.j(i, 1);
        return r;
    }

    @Override
    public final defpackage.bne m(int r25, defpackage.bne r26, long r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kua.m(int, bne, long):bne");
    }

    @Override
    public final int o() {
        return 1;
    }
}

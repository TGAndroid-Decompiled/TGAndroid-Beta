package defpackage;

import android.net.Uri;
public final class awa extends l2c {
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
    public final cif o;
    public final nz6 p;
    public final hz6 q;

    static {
        az6 az6Var = new az6();
        az6Var.a = "SinglePeriodTimeline";
        az6Var.b = Uri.EMPTY;
        az6Var.a();
    }

    public awa(long j, long j2, long j3, long j4, long j5, long j6, boolean z, boolean z2, boolean z3, cif cifVar, nz6 nz6Var, hz6 hz6Var) {
        this.e = j;
        this.f = j2;
        this.h = j3;
        this.i = j4;
        this.j = j5;
        this.k = j6;
        this.l = z;
        this.m = z2;
        this.n = z3;
        this.o = cifVar;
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
    public final i2c f(int i, i2c i2cVar, boolean z) {
        Object obj;
        o7f.j(i, 1);
        if (z) {
            obj = r;
        } else {
            obj = null;
        }
        Object obj2 = obj;
        ha haVar = ha.c;
        i2cVar.h(null, obj2, 0, this.h, -this.j, false);
        return i2cVar;
    }

    @Override
    public final int h() {
        return 1;
    }

    @Override
    public final Object l(int i) {
        o7f.j(i, 1);
        return r;
    }

    @Override
    public final defpackage.k2c m(int r25, defpackage.k2c r26, long r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.awa.m(int, k2c, long):k2c");
    }

    @Override
    public final int o() {
        return 1;
    }
}

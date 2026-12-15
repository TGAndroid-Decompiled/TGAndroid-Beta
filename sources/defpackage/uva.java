package defpackage;

import android.net.Uri;
public final class uva extends a2c {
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
    public final ohf o;
    public final hz6 p;
    public final bz6 q;

    static {
        uy6 uy6Var = new uy6();
        uy6Var.a = "SinglePeriodTimeline";
        uy6Var.b = Uri.EMPTY;
        uy6Var.a();
    }

    public uva(long j, long j2, long j3, long j4, long j5, long j6, boolean z, boolean z2, boolean z3, ohf ohfVar, hz6 hz6Var, bz6 bz6Var) {
        this.e = j;
        this.f = j2;
        this.h = j3;
        this.i = j4;
        this.j = j5;
        this.k = j6;
        this.l = z;
        this.m = z2;
        this.n = z3;
        this.o = ohfVar;
        hz6Var.getClass();
        this.p = hz6Var;
        this.q = bz6Var;
    }

    @Override
    public final int b(Object obj) {
        if (r != obj) {
            return -1;
        }
        return 0;
    }

    @Override
    public final x1c f(int i, x1c x1cVar, boolean z) {
        Object obj;
        a7f.j(i, 1);
        if (z) {
            obj = r;
        } else {
            obj = null;
        }
        Object obj2 = obj;
        ha haVar = ha.c;
        x1cVar.h(null, obj2, 0, this.h, -this.j, false);
        return x1cVar;
    }

    @Override
    public final int h() {
        return 1;
    }

    @Override
    public final Object l(int i) {
        a7f.j(i, 1);
        return r;
    }

    @Override
    public final defpackage.z1c m(int r25, defpackage.z1c r26, long r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uva.m(int, z1c, long):z1c");
    }

    @Override
    public final int o() {
        return 1;
    }
}

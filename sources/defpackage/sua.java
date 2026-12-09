package defpackage;

import android.net.Uri;
public final class sua extends o0c {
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
    public final egf o;
    public final yy6 p;
    public final sy6 q;

    static {
        ly6 ly6Var = new ly6();
        ly6Var.a = "SinglePeriodTimeline";
        ly6Var.b = Uri.EMPTY;
        ly6Var.a();
    }

    public sua(long j, long j2, long j3, long j4, long j5, long j6, boolean z, boolean z2, boolean z3, egf egfVar, yy6 yy6Var, sy6 sy6Var) {
        this.e = j;
        this.f = j2;
        this.h = j3;
        this.i = j4;
        this.j = j5;
        this.k = j6;
        this.l = z;
        this.m = z2;
        this.n = z3;
        this.o = egfVar;
        yy6Var.getClass();
        this.p = yy6Var;
        this.q = sy6Var;
    }

    @Override
    public final int b(Object obj) {
        if (r != obj) {
            return -1;
        }
        return 0;
    }

    @Override
    public final l0c f(int i, l0c l0cVar, boolean z) {
        Object obj;
        p5f.j(i, 1);
        if (z) {
            obj = r;
        } else {
            obj = null;
        }
        Object obj2 = obj;
        ga gaVar = ga.c;
        l0cVar.h(null, obj2, 0, this.h, -this.j, false);
        return l0cVar;
    }

    @Override
    public final int h() {
        return 1;
    }

    @Override
    public final Object l(int i) {
        p5f.j(i, 1);
        return r;
    }

    @Override
    public final defpackage.n0c m(int r25, defpackage.n0c r26, long r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sua.m(int, n0c, long):n0c");
    }

    @Override
    public final int o() {
        return 1;
    }
}

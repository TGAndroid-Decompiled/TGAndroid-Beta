package defpackage;

import android.net.Uri;
public final class s5b extends wcc {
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
    public final vrf o;
    public final s67 p;
    public final m67 q;

    static {
        f67 f67Var = new f67();
        f67Var.b = "SinglePeriodTimeline";
        f67Var.e = Uri.EMPTY;
        f67Var.a();
    }

    public s5b(long j, long j2, long j3, long j4, long j5, long j6, boolean z, boolean z2, boolean z3, vrf vrfVar, s67 s67Var, m67 m67Var) {
        this.e = j;
        this.f = j2;
        this.h = j3;
        this.i = j4;
        this.j = j5;
        this.k = j6;
        this.l = z;
        this.m = z2;
        this.n = z3;
        this.o = vrfVar;
        s67Var.getClass();
        this.p = s67Var;
        this.q = m67Var;
    }

    @Override
    public final int b(Object obj) {
        if (r != obj) {
            return -1;
        }
        return 0;
    }

    @Override
    public final tcc f(int i, tcc tccVar, boolean z) {
        Object obj;
        alf.j(i, 1);
        if (z) {
            obj = r;
        } else {
            obj = null;
        }
        Object obj2 = obj;
        ha haVar = ha.c;
        tccVar.h(null, obj2, 0, this.h, -this.j, false);
        return tccVar;
    }

    @Override
    public final int h() {
        return 1;
    }

    @Override
    public final Object l(int i) {
        alf.j(i, 1);
        return r;
    }

    @Override
    public final defpackage.vcc m(int r25, defpackage.vcc r26, long r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s5b.m(int, vcc, long):vcc");
    }

    @Override
    public final int o() {
        return 1;
    }
}

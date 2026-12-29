package defpackage;

import android.net.Uri;
public final class ewa extends dqe {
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
    public final yji o;
    public final u07 p;
    public final o07 q;

    static {
        h07 h07Var = new h07();
        h07Var.b = "SinglePeriodTimeline";
        h07Var.e = Uri.EMPTY;
        h07Var.a();
    }

    public ewa(long j, long j2, long j3, long j4, long j5, long j6, boolean z, boolean z2, boolean z3, yji yjiVar, u07 u07Var, o07 o07Var) {
        this.e = j;
        this.f = j2;
        this.h = j3;
        this.i = j4;
        this.j = j5;
        this.k = j6;
        this.l = z;
        this.m = z2;
        this.n = z3;
        this.o = yjiVar;
        u07Var.getClass();
        this.p = u07Var;
        this.q = o07Var;
    }

    @Override
    public final int b(Object obj) {
        if (r != obj) {
            return -1;
        }
        return 0;
    }

    @Override
    public final aqe f(int i, aqe aqeVar, boolean z) {
        Object obj;
        wyh.j(i, 1);
        if (z) {
            obj = r;
        } else {
            obj = null;
        }
        Object obj2 = obj;
        fa faVar = fa.c;
        aqeVar.h(null, obj2, 0, this.h, -this.j, false);
        return aqeVar;
    }

    @Override
    public final int h() {
        return 1;
    }

    @Override
    public final Object l(int i) {
        wyh.j(i, 1);
        return r;
    }

    @Override
    public final defpackage.cqe m(int r25, defpackage.cqe r26, long r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ewa.m(int, cqe, long):cqe");
    }

    @Override
    public final int o() {
        return 1;
    }
}

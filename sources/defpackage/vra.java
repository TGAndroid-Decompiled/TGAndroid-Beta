package defpackage;

import android.net.Uri;
public final class vra extends wxb {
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
    public final qdf o;
    public final bx6 p;
    public final vw6 q;

    static {
        ow6 ow6Var = new ow6();
        ow6Var.a = "SinglePeriodTimeline";
        ow6Var.b = Uri.EMPTY;
        ow6Var.a();
    }

    public vra(long j, long j2, long j3, long j4, long j5, long j6, boolean z, boolean z2, boolean z3, qdf qdfVar, bx6 bx6Var, vw6 vw6Var) {
        this.e = j;
        this.f = j2;
        this.h = j3;
        this.i = j4;
        this.j = j5;
        this.k = j6;
        this.l = z;
        this.m = z2;
        this.n = z3;
        this.o = qdfVar;
        bx6Var.getClass();
        this.p = bx6Var;
        this.q = vw6Var;
    }

    @Override
    public final int b(Object obj) {
        if (r != obj) {
            return -1;
        }
        return 0;
    }

    @Override
    public final txb f(int i, txb txbVar, boolean z) {
        Object obj;
        v2f.j(i, 1);
        if (z) {
            obj = r;
        } else {
            obj = null;
        }
        Object obj2 = obj;
        ea eaVar = ea.c;
        txbVar.h(null, obj2, 0, this.h, -this.j, false);
        return txbVar;
    }

    @Override
    public final int h() {
        return 1;
    }

    @Override
    public final Object l(int i) {
        v2f.j(i, 1);
        return r;
    }

    @Override
    public final defpackage.vxb m(int r25, defpackage.vxb r26, long r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vra.m(int, vxb, long):vxb");
    }

    @Override
    public final int o() {
        return 1;
    }
}

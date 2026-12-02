package defpackage;

import java.util.List;
public final class pd0 implements fa4 {
    public final d38 a;
    public final od0 b;
    public final boolean c;
    public final mpf d;
    public byte e;
    public ha4 f;
    public qd0 g;
    public long h;
    public jj2[] i;
    public long j;
    public jj2 k;
    public int l;
    public long m;
    public long n;
    public int o;
    public boolean p;

    public pd0(int i, mpf mpfVar) {
        this.d = mpfVar;
        this.c = (i & 1) == 0;
        this.a = new d38(12);
        this.b = new Object();
        this.f = new xgf((byte) 22);
        this.i = new jj2[0];
        this.m = -1L;
        this.n = -1L;
        this.l = -1;
        this.h = -9223372036854775807L;
    }

    @Override
    public final int b(defpackage.ga4 r26, defpackage.t21 r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pd0.b(ga4, t21):int");
    }

    @Override
    public final boolean c(ga4 ga4Var) {
        d38 d38Var = this.a;
        ((bd3) ga4Var).d(d38Var.a, 0, 12, false);
        d38Var.N(0);
        if (d38Var.o() == 1179011410) {
            d38Var.O(4);
            if (d38Var.o() == 541677121) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final void d(long j, long j2) {
        jj2[] jj2VarArr;
        this.j = -1L;
        this.k = null;
        for (jj2 jj2Var : this.i) {
            if (jj2Var.l == 0) {
                jj2Var.j = 0;
            } else {
                jj2Var.j = jj2Var.o[hic.f(jj2Var.n, j, true)];
            }
        }
        if (j == 0) {
            if (this.i.length == 0) {
                this.e = (byte) 0;
                return;
            } else {
                this.e = (byte) 3;
                return;
            }
        }
        this.e = (byte) 6;
    }

    @Override
    public final List e() {
        hs5 hs5Var = js5.b;
        return te9.e;
    }

    @Override
    public final void f(ha4 ha4Var) {
        this.e = (byte) 0;
        if (this.c) {
            ha4Var = new qk4(ha4Var, this.d);
        }
        this.f = ha4Var;
        this.j = -1L;
    }

    @Override
    public final fa4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}

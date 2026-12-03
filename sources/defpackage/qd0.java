package defpackage;

import java.util.List;
public final class qd0 implements fa4 {
    public final d38 a;
    public final pd0 b;
    public final boolean c;
    public final lpf d;
    public byte e;
    public ha4 f;
    public rd0 g;
    public long h;
    public kj2[] i;
    public long j;
    public kj2 k;
    public int l;
    public long m;
    public long n;
    public int o;
    public boolean p;

    public qd0(int i, lpf lpfVar) {
        this.d = lpfVar;
        this.c = (i & 1) == 0;
        this.a = new d38(12);
        this.b = new Object();
        this.f = new wgf((byte) 22);
        this.i = new kj2[0];
        this.m = -1L;
        this.n = -1L;
        this.l = -1;
        this.h = -9223372036854775807L;
    }

    @Override
    public final int b(defpackage.ga4 r26, defpackage.u21 r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qd0.b(ga4, u21):int");
    }

    @Override
    public final boolean c(ga4 ga4Var) {
        d38 d38Var = this.a;
        ((cd3) ga4Var).d(d38Var.a, 0, 12, false);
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
        kj2[] kj2VarArr;
        this.j = -1L;
        this.k = null;
        for (kj2 kj2Var : this.i) {
            if (kj2Var.l == 0) {
                kj2Var.j = 0;
            } else {
                kj2Var.j = kj2Var.o[hic.f(kj2Var.n, j, true)];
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
        is5 is5Var = ks5.b;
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

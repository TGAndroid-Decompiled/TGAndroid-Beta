package defpackage;

import java.util.List;
public final class qd0 implements ea4 {
    public final l48 a;
    public final pd0 b;
    public final boolean c;
    public final arf d;
    public byte e;
    public ga4 f;
    public rd0 g;
    public long h;
    public jj2[] i;
    public long j;
    public jj2 k;
    public int l;
    public long m;
    public long n;
    public int o;
    public boolean p;

    public qd0(int i, arf arfVar) {
        this.d = arfVar;
        this.c = (i & 1) == 0;
        this.a = new l48(12);
        this.b = new Object();
        this.f = new lif((byte) 22);
        this.i = new jj2[0];
        this.m = -1L;
        this.n = -1L;
        this.l = -1;
        this.h = -9223372036854775807L;
    }

    @Override
    public final int b(defpackage.fa4 r26, defpackage.u21 r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qd0.b(fa4, u21):int");
    }

    @Override
    public final boolean c(fa4 fa4Var) {
        l48 l48Var = this.a;
        ((bd3) fa4Var).d(l48Var.a, 0, 12, false);
        l48Var.N(0);
        if (l48Var.o() == 1179011410) {
            l48Var.O(4);
            if (l48Var.o() == 541677121) {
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
                jj2Var.j = jj2Var.o[wjc.f(jj2Var.n, j, true)];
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
        ps5 ps5Var = rs5.b;
        return yf9.e;
    }

    @Override
    public final void f(ga4 ga4Var) {
        this.e = (byte) 0;
        if (this.c) {
            ga4Var = new bl4(ga4Var, this.d);
        }
        this.f = ga4Var;
        this.j = -1L;
    }

    @Override
    public final ea4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}

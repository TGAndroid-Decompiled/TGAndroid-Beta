package defpackage;

import java.util.List;
public final class kf0 implements mf4 {
    public final te8 a;
    public final jf0 b;
    public final boolean c;
    public final ceh d;
    public byte e;
    public of4 f;
    public lf0 g;
    public long h;
    public cm2[] i;
    public long j;
    public cm2 k;
    public int l;
    public long m;
    public long n;
    public int o;
    public boolean p;

    public kf0(int i, ceh cehVar) {
        this.d = cehVar;
        this.c = (i & 1) == 0;
        this.a = new te8(12);
        this.b = new Object();
        this.f = new ceh((byte) 23);
        this.i = new cm2[0];
        this.m = -1L;
        this.n = -1L;
        this.l = -1;
        this.h = -9223372036854775807L;
    }

    @Override
    public final int b(defpackage.nf4 r26, defpackage.q41 r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kf0.b(nf4, q41):int");
    }

    @Override
    public final boolean c(nf4 nf4Var) {
        te8 te8Var = this.a;
        ((pg3) nf4Var).e(te8Var.a, 0, 12, false);
        te8Var.N(0);
        if (te8Var.o() == 1179011410) {
            te8Var.O(4);
            if (te8Var.o() == 541677121) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final void d(long j, long j2) {
        cm2[] cm2VarArr;
        this.j = -1L;
        this.k = null;
        for (cm2 cm2Var : this.i) {
            if (cm2Var.l == 0) {
                cm2Var.j = 0;
            } else {
                cm2Var.j = cm2Var.o[ghe.f(cm2Var.n, j, true)];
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
        vv4 vv4Var = t06.b;
        return tq9.e;
    }

    @Override
    public final void f(of4 of4Var) {
        this.e = (byte) 0;
        if (this.c) {
            of4Var = new mq4(of4Var, this.d);
        }
        this.f = of4Var;
        this.j = -1L;
    }

    @Override
    public final mf4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}

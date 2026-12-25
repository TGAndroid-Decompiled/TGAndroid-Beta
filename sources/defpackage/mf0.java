package defpackage;

import java.util.List;
public final class mf0 implements rf4 {
    public final yd8 a;
    public final lf0 b;
    public final boolean c;
    public final ntf d;
    public byte e;
    public tf4 f;
    public nf0 g;
    public long h;
    public im2[] i;
    public long j;
    public im2 k;
    public int l;
    public long m;
    public long n;
    public int o;
    public boolean p;

    public mf0(int i, ntf ntfVar) {
        this.d = ntfVar;
        this.c = (i & 1) == 0;
        this.a = new yd8(12);
        this.b = new Object();
        this.f = new ntf((byte) 23);
        this.i = new im2[0];
        this.m = -1L;
        this.n = -1L;
        this.l = -1;
        this.h = -9223372036854775807L;
    }

    @Override
    public final int b(defpackage.sf4 r26, defpackage.u41 r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mf0.b(sf4, u41):int");
    }

    @Override
    public final boolean c(sf4 sf4Var) {
        yd8 yd8Var = this.a;
        ((vg3) sf4Var).h(yd8Var.a, 0, 12, false);
        yd8Var.N(0);
        if (yd8Var.o() == 1179011410) {
            yd8Var.O(4);
            if (yd8Var.o() == 541677121) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final void d(long j, long j2) {
        im2[] im2VarArr;
        this.j = -1L;
        this.k = null;
        for (im2 im2Var : this.i) {
            if (im2Var.l == 0) {
                im2Var.j = 0;
            } else {
                im2Var.j = im2Var.o[swc.f(im2Var.n, j, true)];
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
        zv4 zv4Var = x06.b;
        return zp9.e;
    }

    @Override
    public final void f(tf4 tf4Var) {
        this.e = (byte) 0;
        if (this.c) {
            tf4Var = new tq4(tf4Var, this.d);
        }
        this.f = tf4Var;
        this.j = -1L;
    }

    @Override
    public final rf4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}

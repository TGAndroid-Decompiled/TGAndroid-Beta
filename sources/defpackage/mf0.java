package defpackage;

import java.util.List;
public final class mf0 implements tf4 {
    public final ye8 a;
    public final lf0 b;
    public final boolean c;
    public final wuf d;
    public byte e;
    public vf4 f;
    public nf0 g;
    public long h;
    public km2[] i;
    public long j;
    public km2 k;
    public int l;
    public long m;
    public long n;
    public int o;
    public boolean p;

    public mf0(int i, wuf wufVar) {
        this.d = wufVar;
        this.c = (i & 1) == 0;
        this.a = new ye8(12);
        this.b = new Object();
        this.f = new wuf((byte) 23);
        this.i = new km2[0];
        this.m = -1L;
        this.n = -1L;
        this.l = -1;
        this.h = -9223372036854775807L;
    }

    @Override
    public final int b(defpackage.uf4 r26, defpackage.w41 r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mf0.b(uf4, w41):int");
    }

    @Override
    public final boolean c(uf4 uf4Var) {
        ye8 ye8Var = this.a;
        ((xg3) uf4Var).h(ye8Var.a, 0, 12, false);
        ye8Var.N(0);
        if (ye8Var.o() == 1179011410) {
            ye8Var.O(4);
            if (ye8Var.o() == 541677121) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final void d(long j, long j2) {
        km2[] km2VarArr;
        this.j = -1L;
        this.k = null;
        for (km2 km2Var : this.i) {
            if (km2Var.l == 0) {
                km2Var.j = 0;
            } else {
                km2Var.j = km2Var.o[ayc.f(km2Var.n, j, true)];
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
        bw4 bw4Var = b16.b;
        return zq9.e;
    }

    @Override
    public final void f(vf4 vf4Var) {
        this.e = (byte) 0;
        if (this.c) {
            vf4Var = new vq4(vf4Var, this.d);
        }
        this.f = vf4Var;
        this.j = -1L;
    }

    @Override
    public final tf4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}

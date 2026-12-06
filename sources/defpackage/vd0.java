package defpackage;

import java.util.List;
public final class vd0 implements ia4 {
    public final r48 a;
    public final ud0 b;
    public final boolean c;
    public final grf d;
    public byte e;
    public ka4 f;
    public wd0 g;
    public long h;
    public oj2[] i;
    public long j;
    public oj2 k;
    public int l;
    public long m;
    public long n;
    public int o;
    public boolean p;

    public vd0(int i, grf grfVar) {
        this.d = grfVar;
        this.c = (i & 1) == 0;
        this.a = new r48(12);
        this.b = new Object();
        this.f = new rif((byte) 22);
        this.i = new oj2[0];
        this.m = -1L;
        this.n = -1L;
        this.l = -1;
        this.h = -9223372036854775807L;
    }

    @Override
    public final int b(defpackage.ja4 r26, defpackage.z21 r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vd0.b(ja4, z21):int");
    }

    @Override
    public final boolean c(ja4 ja4Var) {
        r48 r48Var = this.a;
        ((hd3) ja4Var).d(r48Var.a, 0, 12, false);
        r48Var.N(0);
        if (r48Var.o() == 1179011410) {
            r48Var.O(4);
            if (r48Var.o() == 541677121) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final void d(long j, long j2) {
        oj2[] oj2VarArr;
        this.j = -1L;
        this.k = null;
        for (oj2 oj2Var : this.i) {
            if (oj2Var.l == 0) {
                oj2Var.j = 0;
            } else {
                oj2Var.j = oj2Var.o[dkc.f(oj2Var.n, j, true)];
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
        ws5 ws5Var = ys5.b;
        return ig9.e;
    }

    @Override
    public final void f(ka4 ka4Var) {
        this.e = (byte) 0;
        if (this.c) {
            ka4Var = new dl4(ka4Var, this.d);
        }
        this.f = ka4Var;
        this.j = -1L;
    }

    @Override
    public final ia4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}

package defpackage;

import java.util.List;
public final class ae0 implements ma4 {
    public final z58 a;
    public final zd0 b;
    public final boolean c;
    public final zrf d;
    public byte e;
    public oa4 f;
    public be0 g;
    public long h;
    public sj2[] i;
    public long j;
    public sj2 k;
    public int l;
    public long m;
    public long n;
    public int o;
    public boolean p;

    public ae0(int i, zrf zrfVar) {
        this.d = zrfVar;
        this.c = (i & 1) == 0;
        this.a = new z58(12);
        this.b = new Object();
        this.f = new kjf((byte) 22);
        this.i = new sj2[0];
        this.m = -1L;
        this.n = -1L;
        this.l = -1;
        this.h = -9223372036854775807L;
    }

    @Override
    public final int b(defpackage.na4 r26, defpackage.e31 r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ae0.b(na4, e31):int");
    }

    @Override
    public final boolean c(na4 na4Var) {
        z58 z58Var = this.a;
        ((md3) na4Var).d(z58Var.a, 0, 12, false);
        z58Var.N(0);
        if (z58Var.o() == 1179011410) {
            z58Var.O(4);
            if (z58Var.o() == 541677121) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final void d(long j, long j2) {
        sj2[] sj2VarArr;
        this.j = -1L;
        this.k = null;
        for (sj2 sj2Var : this.i) {
            if (sj2Var.l == 0) {
                sj2Var.j = 0;
            } else {
                sj2Var.j = sj2Var.o[wkc.f(sj2Var.n, j, true)];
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
        au5 au5Var = cu5.b;
        return mh9.e;
    }

    @Override
    public final void f(oa4 oa4Var) {
        this.e = (byte) 0;
        if (this.c) {
            oa4Var = new hl4(oa4Var, this.d);
        }
        this.f = oa4Var;
        this.j = -1L;
    }

    @Override
    public final ma4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}

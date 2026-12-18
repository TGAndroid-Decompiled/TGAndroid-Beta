package defpackage;

import java.util.List;
public final class me0 implements pe4 {
    public final jd8 a;
    public final le0 b;
    public final boolean c;
    public final jsf d;
    public byte e;
    public re4 f;
    public ne0 g;
    public long h;
    public hl2[] i;
    public long j;
    public hl2 k;
    public int l;
    public long m;
    public long n;
    public int o;
    public boolean p;

    public me0(int i, jsf jsfVar) {
        this.d = jsfVar;
        this.c = (i & 1) == 0;
        this.a = new jd8(12);
        this.b = new Object();
        this.f = new jsf((byte) 23);
        this.i = new hl2[0];
        this.m = -1L;
        this.n = -1L;
        this.l = -1;
        this.h = -9223372036854775807L;
    }

    @Override
    public final int b(defpackage.qe4 r26, defpackage.w31 r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.me0.b(qe4, w31):int");
    }

    @Override
    public final boolean c(qe4 qe4Var) {
        jd8 jd8Var = this.a;
        ((tf3) qe4Var).l(jd8Var.a, 0, 12, false);
        jd8Var.N(0);
        if (jd8Var.o() == 1179011410) {
            jd8Var.O(4);
            if (jd8Var.o() == 541677121) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final void d(long j, long j2) {
        hl2[] hl2VarArr;
        this.j = -1L;
        this.k = null;
        for (hl2 hl2Var : this.i) {
            if (hl2Var.l == 0) {
                hl2Var.j = 0;
            } else {
                hl2Var.j = hl2Var.o[ovc.f(hl2Var.n, j, true)];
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
        xu4 xu4Var = uz5.b;
        return hp9.e;
    }

    @Override
    public final void f(re4 re4Var) {
        this.e = (byte) 0;
        if (this.c) {
            re4Var = new pp4(re4Var, this.d);
        }
        this.f = re4Var;
        this.j = -1L;
    }

    @Override
    public final pe4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}

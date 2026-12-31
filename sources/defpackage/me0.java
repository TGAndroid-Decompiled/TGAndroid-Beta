package defpackage;

import java.util.List;
public final class me0 implements w94 {
    public final h48 a;
    public final le0 b;
    public final boolean c;
    public final jri d;
    public byte e;
    public y94 f;
    public ne0 g;
    public long h;
    public di2[] i;
    public long j;
    public di2 k;
    public int l;
    public long m;
    public long n;
    public int o;
    public boolean p;

    public me0(int i, jri jriVar) {
        this.d = jriVar;
        this.c = (i & 1) == 0;
        this.a = new h48(12);
        this.b = new Object();
        this.f = new yj2((byte) 24);
        this.i = new di2[0];
        this.m = -1L;
        this.n = -1L;
        this.l = -1;
        this.h = -9223372036854775807L;
    }

    @Override
    public final int b(defpackage.x94 r26, defpackage.d31 r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.me0.b(x94, d31):int");
    }

    @Override
    public final boolean c(x94 x94Var) {
        h48 h48Var = this.a;
        ((ec3) x94Var).f(h48Var.a, 0, 12, false);
        h48Var.N(0);
        if (h48Var.o() == 1179011410) {
            h48Var.O(4);
            if (h48Var.o() == 541677121) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final void d(long j, long j2) {
        di2[] di2VarArr;
        this.j = -1L;
        this.k = null;
        for (di2 di2Var : this.i) {
            if (di2Var.l == 0) {
                di2Var.j = 0;
            } else {
                di2Var.j = di2Var.o[pjf.f(di2Var.n, j, true)];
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
        mp4 mp4Var = vr5.b;
        return wd9.e;
    }

    @Override
    public final void f(y94 y94Var) {
        this.e = (byte) 0;
        if (this.c) {
            y94Var = new gk4(y94Var, this.d);
        }
        this.f = y94Var;
        this.j = -1L;
    }

    @Override
    public final w94 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}

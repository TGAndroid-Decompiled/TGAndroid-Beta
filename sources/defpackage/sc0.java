package defpackage;

import java.util.List;
public final class sc0 implements n84 {
    public final b08 a;
    public final rc0 b;
    public final boolean c;
    public final rlf d;
    public byte e;
    public p84 f;
    public tc0 g;
    public long h;
    public ci2[] i;
    public long j;
    public ci2 k;
    public int l;
    public long m;
    public long n;
    public int o;
    public boolean p;

    public sc0(int i, rlf rlfVar) {
        this.d = rlfVar;
        this.c = (i & 1) == 0;
        this.a = new b08(12);
        this.b = new Object();
        this.f = new cdf((byte) 22);
        this.i = new ci2[0];
        this.m = -1L;
        this.n = -1L;
        this.l = -1;
        this.h = -9223372036854775807L;
    }

    @Override
    public final int b(defpackage.o84 r26, defpackage.w11 r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sc0.b(o84, w11):int");
    }

    @Override
    public final boolean c(o84 o84Var) {
        b08 b08Var = this.a;
        ((lb3) o84Var).d(b08Var.a, 0, 12, false);
        b08Var.N(0);
        if (b08Var.o() == 1179011410) {
            b08Var.O(4);
            if (b08Var.o() == 541677121) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final void d(long j, long j2) {
        ci2[] ci2VarArr;
        this.j = -1L;
        this.k = null;
        for (ci2 ci2Var : this.i) {
            if (ci2Var.l == 0) {
                ci2Var.j = 0;
            } else {
                ci2Var.j = ci2Var.o[xec.f(ci2Var.n, j, true)];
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
        mp5 mp5Var = op5.b;
        return rb9.e;
    }

    @Override
    public final void f(p84 p84Var) {
        this.e = (byte) 0;
        if (this.c) {
            p84Var = new si4(p84Var, this.d);
        }
        this.f = p84Var;
        this.j = -1L;
    }

    @Override
    public final n84 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}

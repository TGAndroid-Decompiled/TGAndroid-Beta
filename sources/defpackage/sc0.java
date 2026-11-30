package defpackage;

import java.util.List;
public final class sc0 implements p84 {
    public final i18 a;
    public final rc0 b;
    public final boolean c;
    public final jnf d;
    public byte e;
    public r84 f;
    public tc0 g;
    public long h;
    public di2[] i;
    public long j;
    public di2 k;
    public int l;
    public long m;
    public long n;
    public int o;
    public boolean p;

    public sc0(int i, jnf jnfVar) {
        this.d = jnfVar;
        this.c = (i & 1) == 0;
        this.a = new i18(12);
        this.b = new Object();
        this.f = new uef((byte) 22);
        this.i = new di2[0];
        this.m = -1L;
        this.n = -1L;
        this.l = -1;
        this.h = -9223372036854775807L;
    }

    @Override
    public final int b(defpackage.q84 r26, defpackage.w11 r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sc0.b(q84, w11):int");
    }

    @Override
    public final boolean c(q84 q84Var) {
        i18 i18Var = this.a;
        ((ob3) q84Var).d(i18Var.a, 0, 12, false);
        i18Var.N(0);
        if (i18Var.o() == 1179011410) {
            i18Var.O(4);
            if (i18Var.o() == 541677121) {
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
                di2Var.j = di2Var.o[egc.f(di2Var.n, j, true)];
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
        qq5 qq5Var = sq5.b;
        return yc9.e;
    }

    @Override
    public final void f(r84 r84Var) {
        this.e = (byte) 0;
        if (this.c) {
            r84Var = new zi4(r84Var, this.d);
        }
        this.f = r84Var;
        this.j = -1L;
    }

    @Override
    public final p84 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}

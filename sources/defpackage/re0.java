package defpackage;

import java.util.List;
public final class re0 implements xb4 {
    public final r88 a;
    public final qe0 b;
    public final boolean c;
    public final yji d;
    public byte e;
    public zb4 f;
    public se0 g;
    public long h;
    public pj2[] i;
    public long j;
    public pj2 k;
    public int l;
    public long m;
    public long n;
    public int o;
    public boolean p;

    public re0(int i, yji yjiVar) {
        this.d = yjiVar;
        this.c = (i & 1) == 0;
        this.a = new r88(12);
        this.b = new Object();
        this.f = new wki((byte) 23);
        this.i = new pj2[0];
        this.m = -1L;
        this.n = -1L;
        this.l = -1;
        this.h = -9223372036854775807L;
    }

    @Override
    public final int b(defpackage.yb4 r26, defpackage.p31 r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.re0.b(yb4, p31):int");
    }

    @Override
    public final boolean c(yb4 yb4Var) {
        r88 r88Var = this.a;
        ((td3) yb4Var).i(r88Var.a, 0, 12, false);
        r88Var.N(0);
        if (r88Var.o() == 1179011410) {
            r88Var.O(4);
            if (r88Var.o() == 541677121) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final void d(long j, long j2) {
        pj2[] pj2VarArr;
        this.j = -1L;
        this.k = null;
        for (pj2 pj2Var : this.i) {
            if (pj2Var.l == 0) {
                pj2Var.j = 0;
            } else {
                pj2Var.j = pj2Var.o[lbf.f(pj2Var.n, j, true)];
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
        yr4 yr4Var = fv5.b;
        return gj9.e;
    }

    @Override
    public final void f(zb4 zb4Var) {
        this.e = (byte) 0;
        if (this.c) {
            zb4Var = new tm4(zb4Var, this.d);
        }
        this.f = zb4Var;
        this.j = -1L;
    }

    @Override
    public final xb4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}

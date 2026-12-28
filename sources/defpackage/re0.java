package defpackage;

import java.util.List;
public final class re0 implements wb4 {
    public final z68 a;
    public final qe0 b;
    public final boolean c;
    public final egi d;
    public byte e;
    public yb4 f;
    public se0 g;
    public long h;
    public oj2[] i;
    public long j;
    public oj2 k;
    public int l;
    public long m;
    public long n;
    public int o;
    public boolean p;

    public re0(int i, egi egiVar) {
        this.d = egiVar;
        this.c = (i & 1) == 0;
        this.a = new z68(12);
        this.b = new Object();
        this.f = new chi((byte) 23);
        this.i = new oj2[0];
        this.m = -1L;
        this.n = -1L;
        this.l = -1;
        this.h = -9223372036854775807L;
    }

    @Override
    public final int b(defpackage.xb4 r26, defpackage.o31 r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.re0.b(xb4, o31):int");
    }

    @Override
    public final boolean c(xb4 xb4Var) {
        z68 z68Var = this.a;
        ((sd3) xb4Var).i(z68Var.a, 0, 12, false);
        z68Var.N(0);
        if (z68Var.o() == 1179011410) {
            z68Var.O(4);
            if (z68Var.o() == 541677121) {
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
                oj2Var.j = oj2Var.o[t7f.f(oj2Var.n, j, true)];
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
        xr4 xr4Var = dv5.b;
        return oh9.e;
    }

    @Override
    public final void f(yb4 yb4Var) {
        this.e = (byte) 0;
        if (this.c) {
            yb4Var = new sm4(yb4Var, this.d);
        }
        this.f = yb4Var;
        this.j = -1L;
    }

    @Override
    public final wb4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}

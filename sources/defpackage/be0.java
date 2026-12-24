package defpackage;

import java.util.List;
public final class be0 implements za4 {
    public final m88 a;
    public final ae0 b;
    public final boolean c;
    public final gxf d;
    public byte e;
    public bb4 f;
    public ce0 g;
    public long h;
    public ek2[] i;
    public long j;
    public ek2 k;
    public int l;
    public long m;
    public long n;
    public int o;
    public boolean p;

    public be0(int i, gxf gxfVar) {
        this.d = gxfVar;
        this.c = (i & 1) == 0;
        this.a = new m88(12);
        this.b = new Object();
        this.f = new rof((byte) 22);
        this.i = new ek2[0];
        this.m = -1L;
        this.n = -1L;
        this.l = -1;
        this.h = -9223372036854775807L;
    }

    @Override
    public final int b(defpackage.ab4 r26, defpackage.b31 r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.be0.b(ab4, b31):int");
    }

    @Override
    public final boolean c(ab4 ab4Var) {
        m88 m88Var = this.a;
        ((sd3) ab4Var).d(m88Var.a, 0, 12, false);
        m88Var.N(0);
        if (m88Var.o() == 1179011410) {
            m88Var.O(4);
            if (m88Var.o() == 541677121) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final void d(long j, long j2) {
        ek2[] ek2VarArr;
        this.j = -1L;
        this.k = null;
        for (ek2 ek2Var : this.i) {
            if (ek2Var.l == 0) {
                ek2Var.j = 0;
            } else {
                ek2Var.j = ek2Var.o[spc.f(ek2Var.n, j, true)];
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
        jv5 jv5Var = lv5.b;
        return gk9.e;
    }

    @Override
    public final void f(bb4 bb4Var) {
        this.e = (byte) 0;
        if (this.c) {
            bb4Var = new sl4(bb4Var, this.d);
        }
        this.f = bb4Var;
        this.j = -1L;
    }

    @Override
    public final za4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}

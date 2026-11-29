package defpackage;

import java.util.List;
public final class sd0 implements h94 {
    public final n08 a;
    public final rd0 b;
    public final boolean c;
    public final dmf d;
    public byte e;
    public j94 f;
    public td0 g;
    public long h;
    public bj2[] i;
    public long j;
    public bj2 k;
    public int l;
    public long m;
    public long n;
    public int o;
    public boolean p;

    public sd0(int i, dmf dmfVar) {
        this.d = dmfVar;
        this.c = (i & 1) == 0;
        this.a = new n08(12);
        this.b = new Object();
        this.f = new odf((byte) 22);
        this.i = new bj2[0];
        this.m = -1L;
        this.n = -1L;
        this.l = -1;
        this.h = -9223372036854775807L;
    }

    @Override
    public final int b(defpackage.i94 r26, defpackage.v21 r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sd0.b(i94, v21):int");
    }

    @Override
    public final boolean c(i94 i94Var) {
        n08 n08Var = this.a;
        ((kc3) i94Var).d(n08Var.a, 0, 12, false);
        n08Var.N(0);
        if (n08Var.o() == 1179011410) {
            n08Var.O(4);
            if (n08Var.o() == 541677121) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final void d(long j, long j2) {
        bj2[] bj2VarArr;
        this.j = -1L;
        this.k = null;
        for (bj2 bj2Var : this.i) {
            if (bj2Var.l == 0) {
                bj2Var.j = 0;
            } else {
                bj2Var.j = bj2Var.o[ifc.f(bj2Var.n, j, true)];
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
        iq5 iq5Var = kq5.b;
        return bc9.e;
    }

    @Override
    public final void f(j94 j94Var) {
        this.e = (byte) 0;
        if (this.c) {
            j94Var = new bj4(j94Var, this.d);
        }
        this.f = j94Var;
        this.j = -1L;
    }

    @Override
    public final h94 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}

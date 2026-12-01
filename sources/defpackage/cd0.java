package defpackage;

import java.util.List;
public final class cd0 implements k94 {
    public final j28 a;
    public final bd0 b;
    public final boolean c;
    public final iof d;
    public byte e;
    public m94 f;
    public dd0 g;
    public long h;
    public wi2[] i;
    public long j;
    public wi2 k;
    public int l;
    public long m;
    public long n;
    public int o;
    public boolean p;

    public cd0(int i, iof iofVar) {
        this.d = iofVar;
        this.c = (i & 1) == 0;
        this.a = new j28(12);
        this.b = new Object();
        this.f = new tff((byte) 22);
        this.i = new wi2[0];
        this.m = -1L;
        this.n = -1L;
        this.l = -1;
        this.h = -9223372036854775807L;
    }

    @Override
    public final int b(defpackage.l94 r26, defpackage.h21 r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cd0.b(l94, h21):int");
    }

    @Override
    public final boolean c(l94 l94Var) {
        j28 j28Var = this.a;
        ((ic3) l94Var).d(j28Var.a, 0, 12, false);
        j28Var.N(0);
        if (j28Var.o() == 1179011410) {
            j28Var.O(4);
            if (j28Var.o() == 541677121) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final void d(long j, long j2) {
        wi2[] wi2VarArr;
        this.j = -1L;
        this.k = null;
        for (wi2 wi2Var : this.i) {
            if (wi2Var.l == 0) {
                wi2Var.j = 0;
            } else {
                wi2Var.j = wi2Var.o[ghc.f(wi2Var.n, j, true)];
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
        mr5 mr5Var = or5.b;
        return zd9.e;
    }

    @Override
    public final void f(m94 m94Var) {
        this.e = (byte) 0;
        if (this.c) {
            m94Var = new wj4(m94Var, this.d);
        }
        this.f = m94Var;
        this.j = -1L;
    }

    @Override
    public final k94 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}

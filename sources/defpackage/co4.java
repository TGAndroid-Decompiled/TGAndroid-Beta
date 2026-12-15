package defpackage;

import java.util.List;
public final class co4 implements cb4 {
    public eb4 f;
    public hcc g;
    public nm7 i;
    public eo4 j;
    public int k;
    public int l;
    public bo4 m;
    public int n;
    public long o;
    public final byte[] a = new byte[42];
    public final v68 b = new v68(0, new byte[32768]);
    public final boolean c = false;
    public final boolean d = false;
    public final e31 e = new Object();
    public byte h = 0;

    @Override
    public final int b(defpackage.db4 r32, defpackage.e31 r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.co4.b(db4, e31):int");
    }

    @Override
    public final boolean c(db4 db4Var) {
        yd3 yd3Var = (yd3) db4Var;
        exe.a(yd3Var, false, false);
        v68 v68Var = new v68(4);
        yd3Var.f(v68Var.a, 0, 4, false);
        if (v68Var.C() != 1716281667) {
            return false;
        }
        return true;
    }

    @Override
    public final void d(long j, long j2) {
        long j3 = 0;
        if (j == 0) {
            this.h = (byte) 0;
        } else {
            bo4 bo4Var = this.m;
            if (bo4Var != null) {
                bo4Var.d(j2);
            }
        }
        if (j2 != 0) {
            j3 = -1;
        }
        this.o = j3;
        this.n = 0;
        this.b.K(0);
    }

    @Override
    public final List e() {
        zu5 zu5Var = bv5.b;
        return li9.e;
    }

    @Override
    public final void f(eb4 eb4Var) {
        this.f = eb4Var;
        this.g = eb4Var.m0(0, 1);
        eb4Var.C();
    }

    @Override
    public final cb4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}

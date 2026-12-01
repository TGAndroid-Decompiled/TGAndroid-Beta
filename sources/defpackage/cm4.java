package defpackage;

import java.util.List;
public final class cm4 implements k94 {
    public m94 f;
    public c7c g;
    public gj7 i;
    public em4 j;
    public int k;
    public int l;
    public bm4 m;
    public int n;
    public long o;
    public final byte[] a = new byte[42];
    public final n28 b = new n28(0, new byte[32768]);
    public final boolean c = false;
    public final boolean d = false;
    public final h21 e = new Object();
    public byte h = 0;

    @Override
    public final int b(defpackage.l94 r32, defpackage.h21 r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cm4.b(l94, h21):int");
    }

    @Override
    public final boolean c(l94 l94Var) {
        ic3 ic3Var = (ic3) l94Var;
        pre.a(ic3Var, false, false);
        n28 n28Var = new n28(4);
        ic3Var.d(n28Var.a, 0, 4, false);
        if (n28Var.C() != 1716281667) {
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
            bm4 bm4Var = this.m;
            if (bm4Var != null) {
                bm4Var.d(j2);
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
        mr5 mr5Var = or5.b;
        return de9.e;
    }

    @Override
    public final void f(m94 m94Var) {
        this.f = m94Var;
        this.g = m94Var.c0(0, 1);
        m94Var.B();
    }

    @Override
    public final k94 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}

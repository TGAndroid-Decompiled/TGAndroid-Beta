package defpackage;

import java.util.List;
public final class dm4 implements l94 {
    public n94 f;
    public a7c g;
    public gj7 i;
    public fm4 j;
    public int k;
    public int l;
    public cm4 m;
    public int n;
    public long o;
    public final byte[] a = new byte[42];
    public final m28 b = new m28(0, new byte[32768]);
    public final boolean c = false;
    public final boolean d = false;
    public final h21 e = new Object();
    public byte h = 0;

    @Override
    public final int b(defpackage.m94 r32, defpackage.h21 r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dm4.b(m94, h21):int");
    }

    @Override
    public final boolean c(m94 m94Var) {
        ic3 ic3Var = (ic3) m94Var;
        ore.a(ic3Var, false, false);
        m28 m28Var = new m28(4);
        ic3Var.d(m28Var.a, 0, 4, false);
        if (m28Var.C() != 1716281667) {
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
            cm4 cm4Var = this.m;
            if (cm4Var != null) {
                cm4Var.d(j2);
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
        nr5 nr5Var = pr5.b;
        return ce9.e;
    }

    @Override
    public final void f(n94 n94Var) {
        this.f = n94Var;
        this.g = n94Var.c0(0, 1);
        n94Var.B();
    }

    @Override
    public final l94 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}

package defpackage;

import java.util.List;
public final class il4 implements h94 {
    public j94 f;
    public y4c g;
    public yh7 i;
    public kl4 j;
    public int k;
    public int l;
    public hl4 m;
    public int n;
    public long o;
    public final byte[] a = new byte[42];
    public final n08 b = new n08(0, new byte[32768]);
    public final boolean c = false;
    public final boolean d = false;
    public final v21 e = new Object();
    public byte h = 0;

    @Override
    public final int b(defpackage.i94 r32, defpackage.v21 r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.il4.b(i94, v21):int");
    }

    @Override
    public final boolean c(i94 i94Var) {
        kc3 kc3Var = (kc3) i94Var;
        woe.a(kc3Var, false, false);
        n08 n08Var = new n08(4);
        kc3Var.d(n08Var.a, 0, 4, false);
        if (n08Var.C() != 1716281667) {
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
            hl4 hl4Var = this.m;
            if (hl4Var != null) {
                hl4Var.d(j2);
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
        iq5 iq5Var = kq5.b;
        return bc9.e;
    }

    @Override
    public final void f(j94 j94Var) {
        this.f = j94Var;
        this.g = j94Var.e0(0, 1);
        j94Var.B();
    }

    @Override
    public final h94 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}

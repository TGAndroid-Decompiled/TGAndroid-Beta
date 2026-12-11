package defpackage;

import java.util.List;
public final class ln4 implements la4 {
    public na4 f;
    public dac g;
    public kl7 i;
    public nn4 j;
    public int k;
    public int l;
    public kn4 m;
    public int n;
    public long o;
    public final byte[] a = new byte[42];
    public final o58 b = new o58(0, new byte[32768]);
    public final boolean c = false;
    public final boolean d = false;
    public final e31 e = new Object();
    public byte h = 0;

    @Override
    public final int b(defpackage.ma4 r32, defpackage.e31 r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ln4.b(ma4, e31):int");
    }

    @Override
    public final boolean c(ma4 ma4Var) {
        kd3 kd3Var = (kd3) ma4Var;
        tue.a(kd3Var, false, false);
        o58 o58Var = new o58(4);
        kd3Var.d(o58Var.a, 0, 4, false);
        if (o58Var.C() != 1716281667) {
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
            kn4 kn4Var = this.m;
            if (kn4Var != null) {
                kn4Var.d(j2);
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
        zt5 zt5Var = bu5.b;
        return dh9.e;
    }

    @Override
    public final void f(na4 na4Var) {
        this.f = na4Var;
        this.g = na4Var.o0(0, 1);
        na4Var.B();
    }

    @Override
    public final la4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}

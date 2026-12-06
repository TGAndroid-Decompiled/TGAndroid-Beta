package defpackage;

import java.util.List;
public final class in4 implements ia4 {
    public ka4 f;
    public p9c g;
    public rk7 i;
    public kn4 j;
    public int k;
    public int l;
    public hn4 m;
    public int n;
    public long o;
    public final byte[] a = new byte[42];
    public final r48 b = new r48(0, new byte[32768]);
    public final boolean c = false;
    public final boolean d = false;
    public final z21 e = new Object();
    public byte h = 0;

    @Override
    public final int b(defpackage.ja4 r32, defpackage.z21 r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.in4.b(ja4, z21):int");
    }

    @Override
    public final boolean c(ja4 ja4Var) {
        hd3 hd3Var = (hd3) ja4Var;
        iue.a(hd3Var, false, false);
        r48 r48Var = new r48(4);
        hd3Var.d(r48Var.a, 0, 4, false);
        if (r48Var.C() != 1716281667) {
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
            hn4 hn4Var = this.m;
            if (hn4Var != null) {
                hn4Var.d(j2);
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
        ws5 ws5Var = ys5.b;
        return ig9.e;
    }

    @Override
    public final void f(ka4 ka4Var) {
        this.f = ka4Var;
        this.g = ka4Var.a0(0, 1);
        ka4Var.B();
    }

    @Override
    public final ia4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}

package defpackage;

import java.util.List;
public final class km4 implements w94 {
    public y94 f;
    public m8f g;
    public ij7 i;
    public mm4 j;
    public int k;
    public int l;
    public jm4 m;
    public int n;
    public long o;
    public final byte[] a = new byte[42];
    public final h48 b = new h48(0, new byte[32768]);
    public final boolean c = false;
    public final boolean d = false;
    public final d31 e = new Object();
    public byte h = 0;

    @Override
    public final int b(defpackage.x94 r32, defpackage.d31 r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.km4.b(x94, d31):int");
    }

    @Override
    public final boolean c(x94 x94Var) {
        ec3 ec3Var = (ec3) x94Var;
        fxh.a(ec3Var, false, false);
        h48 h48Var = new h48(4);
        ec3Var.f(h48Var.a, 0, 4, false);
        if (h48Var.C() != 1716281667) {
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
            jm4 jm4Var = this.m;
            if (jm4Var != null) {
                jm4Var.d(j2);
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
        mp4 mp4Var = vr5.b;
        return wd9.e;
    }

    @Override
    public final void f(y94 y94Var) {
        this.f = y94Var;
        this.g = y94Var.D1(0, 1);
        y94Var.O0();
    }

    @Override
    public final w94 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}

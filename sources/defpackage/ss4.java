package defpackage;

import java.util.List;
public final class ss4 implements mf4 {
    public of4 f;
    public z5e g;
    public mt7 i;
    public vs4 j;
    public int k;
    public int l;
    public rs4 m;
    public int n;
    public long o;
    public final byte[] a = new byte[42];
    public final te8 b = new te8(0, new byte[32768]);
    public final boolean c = false;
    public final boolean d = false;
    public final q41 e = new Object();
    public byte h = 0;

    @Override
    public final int b(defpackage.nf4 r32, defpackage.q41 r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ss4.b(nf4, q41):int");
    }

    @Override
    public final boolean c(nf4 nf4Var) {
        pg3 pg3Var = (pg3) nf4Var;
        jug.a(pg3Var, false, false);
        te8 te8Var = new te8(4);
        pg3Var.e(te8Var.a, 0, 4, false);
        if (te8Var.C() != 1716281667) {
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
            rs4 rs4Var = this.m;
            if (rs4Var != null) {
                rs4Var.d(j2);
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
        vv4 vv4Var = t06.b;
        return tq9.e;
    }

    @Override
    public final void f(of4 of4Var) {
        this.f = of4Var;
        this.g = of4Var.E0(0, 1);
        of4Var.S();
    }

    @Override
    public final mf4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}

package defpackage;

import java.util.List;
public final class ur4 implements pe4 {
    public re4 f;
    public rkc g;
    public es7 i;
    public wr4 j;
    public int k;
    public int l;
    public tr4 m;
    public int n;
    public long o;
    public final byte[] a = new byte[42];
    public final jd8 b = new jd8(0, new byte[32768]);
    public final boolean c = false;
    public final boolean d = false;
    public final w31 e = new Object();
    public byte h = 0;

    @Override
    public final int b(defpackage.qe4 r32, defpackage.w31 r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ur4.b(qe4, w31):int");
    }

    @Override
    public final boolean c(qe4 qe4Var) {
        tf3 tf3Var = (tf3) qe4Var;
        p8f.a(tf3Var, false, false);
        jd8 jd8Var = new jd8(4);
        tf3Var.l(jd8Var.a, 0, 4, false);
        if (jd8Var.C() != 1716281667) {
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
            tr4 tr4Var = this.m;
            if (tr4Var != null) {
                tr4Var.d(j2);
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
        xu4 xu4Var = uz5.b;
        return hp9.e;
    }

    @Override
    public final void f(re4 re4Var) {
        this.f = re4Var;
        this.g = re4Var.I1(0, 1);
        re4Var.E0();
    }

    @Override
    public final pe4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}

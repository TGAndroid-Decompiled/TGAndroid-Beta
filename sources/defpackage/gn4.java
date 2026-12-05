package defpackage;

import java.util.List;
public final class gn4 implements ea4 {
    public ga4 f;
    public j9c g;
    public lk7 i;
    public in4 j;
    public int k;
    public int l;
    public fn4 m;
    public int n;
    public long o;
    public final byte[] a = new byte[42];
    public final l48 b = new l48(0, new byte[32768]);
    public final boolean c = false;
    public final boolean d = false;
    public final u21 e = new Object();
    public byte h = 0;

    @Override
    public final int b(defpackage.fa4 r32, defpackage.u21 r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gn4.b(fa4, u21):int");
    }

    @Override
    public final boolean c(fa4 fa4Var) {
        bd3 bd3Var = (bd3) fa4Var;
        due.a(bd3Var, false, false);
        l48 l48Var = new l48(4);
        bd3Var.d(l48Var.a, 0, 4, false);
        if (l48Var.C() != 1716281667) {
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
            fn4 fn4Var = this.m;
            if (fn4Var != null) {
                fn4Var.d(j2);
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
        ps5 ps5Var = rs5.b;
        return yf9.e;
    }

    @Override
    public final void f(ga4 ga4Var) {
        this.f = ga4Var;
        this.g = ga4Var.e0(0, 1);
        ga4Var.B();
    }

    @Override
    public final ea4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}

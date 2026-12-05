package defpackage;

import java.util.List;
public final class iq4 implements ea4 {
    public final l48 a = new l48(4);
    public final l48 b = new l48(9);
    public final l48 c = new l48(11);
    public final l48 d = new l48();
    public final e1a e;
    public ga4 f;
    public byte g;
    public boolean h;
    public long i;
    public int j;
    public short k;
    public int l;
    public long m;
    public boolean n;
    public x40 o;
    public znc p;

    public iq4() {
        ?? b43Var = new b43(new rq3());
        b43Var.b = -9223372036854775807L;
        b43Var.c = new long[0];
        b43Var.d = new long[0];
        this.e = b43Var;
        this.g = (byte) 1;
    }

    @Override
    public final int b(defpackage.fa4 r34, defpackage.u21 r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iq4.b(fa4, u21):int");
    }

    @Override
    public final boolean c(fa4 fa4Var) {
        l48 l48Var = this.a;
        bd3 bd3Var = (bd3) fa4Var;
        bd3Var.d(l48Var.a, 0, 3, false);
        l48Var.N(0);
        if (l48Var.D() == 4607062) {
            bd3Var.d(l48Var.a, 0, 2, false);
            l48Var.N(0);
            if ((l48Var.H() & 250) == 0) {
                bd3Var.d(l48Var.a, 0, 4, false);
                l48Var.N(0);
                int m = l48Var.m();
                bd3Var.f = 0;
                bd3Var.a(m, false);
                bd3Var.d(l48Var.a, 0, 4, false);
                l48Var.N(0);
                if (l48Var.m() == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void d(long j, long j2) {
        if (j == 0) {
            this.g = (byte) 1;
            this.h = false;
        } else {
            this.g = (byte) 3;
        }
        this.j = 0;
    }

    @Override
    public final List e() {
        ps5 ps5Var = rs5.b;
        return yf9.e;
    }

    @Override
    public final void f(ga4 ga4Var) {
        this.f = ga4Var;
    }

    public final l48 g(bd3 bd3Var) {
        int i = this.l;
        l48 l48Var = this.d;
        byte[] bArr = l48Var.a;
        if (i > bArr.length) {
            l48Var.L(0, new byte[Math.max(bArr.length << 1, i)]);
        } else {
            l48Var.N(0);
        }
        l48Var.M(this.l);
        bd3Var.c(l48Var.a, 0, this.l, false);
        return l48Var;
    }

    @Override
    public final ea4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}

package defpackage;

import java.util.List;
public final class aq4 implements fa4 {
    public final d38 a = new d38(4);
    public final d38 b = new d38(9);
    public final d38 c = new d38(11);
    public final d38 d = new d38();
    public final xz9 e;
    public ha4 f;
    public byte g;
    public boolean h;
    public long i;
    public int j;
    public short k;
    public int l;
    public long m;
    public boolean n;
    public x40 o;
    public kmc p;

    public aq4() {
        ?? c43Var = new c43(new rq3());
        c43Var.b = -9223372036854775807L;
        c43Var.c = new long[0];
        c43Var.d = new long[0];
        this.e = c43Var;
        this.g = (byte) 1;
    }

    @Override
    public final int b(defpackage.ga4 r34, defpackage.u21 r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aq4.b(ga4, u21):int");
    }

    @Override
    public final boolean c(ga4 ga4Var) {
        d38 d38Var = this.a;
        cd3 cd3Var = (cd3) ga4Var;
        cd3Var.d(d38Var.a, 0, 3, false);
        d38Var.N(0);
        if (d38Var.D() == 4607062) {
            cd3Var.d(d38Var.a, 0, 2, false);
            d38Var.N(0);
            if ((d38Var.H() & 250) == 0) {
                cd3Var.d(d38Var.a, 0, 4, false);
                d38Var.N(0);
                int m = d38Var.m();
                cd3Var.f = 0;
                cd3Var.a(m, false);
                cd3Var.d(d38Var.a, 0, 4, false);
                d38Var.N(0);
                if (d38Var.m() == 0) {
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
        is5 is5Var = ks5.b;
        return te9.e;
    }

    @Override
    public final void f(ha4 ha4Var) {
        this.f = ha4Var;
    }

    public final d38 g(cd3 cd3Var) {
        int i = this.l;
        d38 d38Var = this.d;
        byte[] bArr = d38Var.a;
        if (i > bArr.length) {
            d38Var.L(0, new byte[Math.max(bArr.length << 1, i)]);
        } else {
            d38Var.N(0);
        }
        d38Var.M(this.l);
        cd3Var.c(d38Var.a, 0, this.l, false);
        return d38Var;
    }

    @Override
    public final fa4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}

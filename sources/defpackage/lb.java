package defpackage;

import java.util.List;
public final class lb implements fa4 {
    public final int a;
    public final d38 d;
    public final ze1 e;
    public ha4 f;
    public long g;
    public boolean j;
    public boolean k;
    public boolean l;
    public final mb b = new mb(0, null, "audio/mp4a-latm", true);
    public final d38 c = new d38(2048);
    public int i = -1;
    public long h = -1;

    public lb(int i) {
        this.a = i;
        d38 d38Var = new d38(10);
        this.d = d38Var;
        byte[] bArr = d38Var.a;
        this.e = new ze1(bArr.length, bArr);
    }

    @Override
    public final int b(defpackage.ga4 r20, defpackage.t21 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lb.b(ga4, t21):int");
    }

    @Override
    public final boolean c(ga4 ga4Var) {
        bd3 bd3Var = (bd3) ga4Var;
        int g = g(bd3Var);
        int i = g;
        int i2 = 0;
        int i3 = 0;
        do {
            d38 d38Var = this.d;
            bd3Var.d(d38Var.a, 0, 2, false);
            d38Var.N(0);
            if ((d38Var.H() & 65526) == 65520) {
                i2++;
                if (i2 >= 4 && i3 > 188) {
                    return true;
                }
                bd3Var.d(d38Var.a, 0, 4, false);
                ze1 ze1Var = this.e;
                ze1Var.l(14);
                int f = ze1Var.f(13);
                if (f <= 6) {
                    i++;
                    bd3Var.f = 0;
                    bd3Var.a(i, false);
                } else {
                    bd3Var.a(f - 6, false);
                    i3 += f;
                }
            } else {
                i++;
                bd3Var.f = 0;
                bd3Var.a(i, false);
            }
            i2 = 0;
            i3 = 0;
        } while (i - g < 8192);
        return false;
    }

    @Override
    public final void d(long j, long j2) {
        this.k = false;
        this.b.d();
        this.g = j2;
    }

    @Override
    public final List e() {
        hs5 hs5Var = js5.b;
        return te9.e;
    }

    @Override
    public final void f(ha4 ha4Var) {
        this.f = ha4Var;
        this.b.h(ha4Var, new jcc(0, 1));
        ha4Var.B();
    }

    public final int g(bd3 bd3Var) {
        int i = 0;
        while (true) {
            d38 d38Var = this.d;
            bd3Var.d(d38Var.a, 0, 10, false);
            d38Var.N(0);
            if (d38Var.D() != 4801587) {
                break;
            }
            d38Var.O(3);
            int z = d38Var.z();
            i += z + 10;
            bd3Var.a(z, false);
        }
        bd3Var.f = 0;
        bd3Var.a(i, false);
        if (this.h == -1) {
            this.h = i;
        }
        return i;
    }

    @Override
    public final fa4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}

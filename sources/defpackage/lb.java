package defpackage;

import java.util.List;
public final class lb implements ea4 {
    public final int a;
    public final l48 d;
    public final af1 e;
    public ga4 f;
    public long g;
    public boolean j;
    public boolean k;
    public boolean l;
    public final mb b = new mb(0, null, "audio/mp4a-latm", true);
    public final l48 c = new l48(2048);
    public int i = -1;
    public long h = -1;

    public lb(int i) {
        this.a = i;
        l48 l48Var = new l48(10);
        this.d = l48Var;
        byte[] bArr = l48Var.a;
        this.e = new af1(bArr.length, bArr);
    }

    @Override
    public final int b(defpackage.fa4 r20, defpackage.u21 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lb.b(fa4, u21):int");
    }

    @Override
    public final boolean c(fa4 fa4Var) {
        bd3 bd3Var = (bd3) fa4Var;
        int g = g(bd3Var);
        int i = g;
        int i2 = 0;
        int i3 = 0;
        do {
            l48 l48Var = this.d;
            bd3Var.d(l48Var.a, 0, 2, false);
            l48Var.N(0);
            if ((l48Var.H() & 65526) == 65520) {
                i2++;
                if (i2 >= 4 && i3 > 188) {
                    return true;
                }
                bd3Var.d(l48Var.a, 0, 4, false);
                af1 af1Var = this.e;
                af1Var.l(14);
                int f = af1Var.f(13);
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
        ps5 ps5Var = rs5.b;
        return yf9.e;
    }

    @Override
    public final void f(ga4 ga4Var) {
        this.f = ga4Var;
        this.b.h(ga4Var, new ydc(0, 1));
        ga4Var.B();
    }

    public final int g(bd3 bd3Var) {
        int i = 0;
        while (true) {
            l48 l48Var = this.d;
            bd3Var.d(l48Var.a, 0, 10, false);
            l48Var.N(0);
            if (l48Var.D() != 4801587) {
                break;
            }
            l48Var.O(3);
            int z = l48Var.z();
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
    public final ea4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}

package defpackage;

import java.util.List;
public final class ob implements mf4 {
    public final int a;
    public final pb b;
    public final te8 c;
    public final te8 d;
    public final xg1 e;
    public of4 f;
    public long g;
    public long h;
    public int i;
    public boolean j;
    public boolean k;
    public boolean l;

    public ob(int i) {
        this.a = (i & 2) != 0 ? i | 1 : i;
        this.b = new pb(0, null, "audio/mp4a-latm", true);
        this.c = new te8(2048);
        this.i = -1;
        this.h = -1L;
        te8 te8Var = new te8(10);
        this.d = te8Var;
        byte[] bArr = te8Var.a;
        this.e = new xg1(bArr.length, bArr);
    }

    @Override
    public final int b(defpackage.nf4 r20, defpackage.q41 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ob.b(nf4, q41):int");
    }

    @Override
    public final boolean c(nf4 nf4Var) {
        pg3 pg3Var = (pg3) nf4Var;
        int g = g(pg3Var);
        int i = g;
        int i2 = 0;
        int i3 = 0;
        do {
            te8 te8Var = this.d;
            pg3Var.e(te8Var.a, 0, 2, false);
            te8Var.N(0);
            if ((te8Var.H() & 65526) == 65520) {
                i2++;
                if (i2 >= 4 && i3 > 188) {
                    return true;
                }
                pg3Var.e(te8Var.a, 0, 4, false);
                xg1 xg1Var = this.e;
                xg1Var.l(14);
                int f = xg1Var.f(13);
                if (f <= 6) {
                    i++;
                    pg3Var.f = 0;
                    pg3Var.a(i, false);
                } else {
                    pg3Var.a(f - 6, false);
                    i3 += f;
                }
            } else {
                i++;
                pg3Var.f = 0;
                pg3Var.a(i, false);
            }
            i2 = 0;
            i3 = 0;
        } while (i - g < 8192);
        return false;
    }

    @Override
    public final void d(long j, long j2) {
        this.k = false;
        this.b.c();
        this.g = j2;
    }

    @Override
    public final List e() {
        vv4 vv4Var = t06.b;
        return tq9.e;
    }

    @Override
    public final void f(of4 of4Var) {
        this.f = of4Var;
        this.b.g(of4Var, new vae(0, 1));
        of4Var.S();
    }

    public final int g(pg3 pg3Var) {
        int i = 0;
        while (true) {
            te8 te8Var = this.d;
            pg3Var.e(te8Var.a, 0, 10, false);
            te8Var.N(0);
            if (te8Var.D() != 4801587) {
                break;
            }
            te8Var.O(3);
            int z = te8Var.z();
            i += z + 10;
            pg3Var.a(z, false);
        }
        pg3Var.f = 0;
        pg3Var.a(i, false);
        if (this.h == -1) {
            this.h = i;
        }
        return i;
    }

    @Override
    public final mf4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}

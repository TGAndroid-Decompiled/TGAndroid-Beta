package defpackage;

import java.util.List;
public final class mb implements wb4 {
    public final int a;
    public final nb b;
    public final z68 c;
    public final z68 d;
    public final of1 e;
    public yb4 f;
    public long g;
    public long h;
    public int i;
    public boolean j;
    public boolean k;
    public boolean l;

    public mb(int i) {
        this.a = (i & 2) != 0 ? i | 1 : i;
        this.b = new nb(0, null, "audio/mp4a-latm", true);
        this.c = new z68(2048);
        this.i = -1;
        this.h = -1L;
        z68 z68Var = new z68(10);
        this.d = z68Var;
        byte[] bArr = z68Var.a;
        this.e = new of1(bArr.length, bArr);
    }

    @Override
    public final int b(defpackage.xb4 r20, defpackage.o31 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mb.b(xb4, o31):int");
    }

    @Override
    public final boolean c(xb4 xb4Var) {
        sd3 sd3Var = (sd3) xb4Var;
        int g = g(sd3Var);
        int i = g;
        int i2 = 0;
        int i3 = 0;
        do {
            z68 z68Var = this.d;
            sd3Var.i(z68Var.a, 0, 2, false);
            z68Var.N(0);
            if ((z68Var.H() & 65526) == 65520) {
                i2++;
                if (i2 >= 4 && i3 > 188) {
                    return true;
                }
                sd3Var.i(z68Var.a, 0, 4, false);
                of1 of1Var = this.e;
                of1Var.l(14);
                int f = of1Var.f(13);
                if (f <= 6) {
                    i++;
                    sd3Var.f = 0;
                    sd3Var.a(i, false);
                } else {
                    sd3Var.a(f - 6, false);
                    i3 += f;
                }
            } else {
                i++;
                sd3Var.f = 0;
                sd3Var.a(i, false);
            }
            i2 = 0;
            i3 = 0;
        } while (i - g < 8192);
        return false;
    }

    @Override
    public final void d(long j, long j2) {
        this.k = false;
        this.b.g();
        this.g = j2;
    }

    @Override
    public final List e() {
        xr4 xr4Var = dv5.b;
        return oh9.e;
    }

    @Override
    public final void f(yb4 yb4Var) {
        this.f = yb4Var;
        this.b.k(yb4Var, new o1f(0, 1));
        yb4Var.n0();
    }

    public final int g(sd3 sd3Var) {
        int i = 0;
        while (true) {
            z68 z68Var = this.d;
            sd3Var.i(z68Var.a, 0, 10, false);
            z68Var.N(0);
            if (z68Var.D() != 4801587) {
                break;
            }
            z68Var.O(3);
            int z = z68Var.z();
            i += z + 10;
            sd3Var.a(z, false);
        }
        sd3Var.f = 0;
        sd3Var.a(i, false);
        if (this.h == -1) {
            this.h = i;
        }
        return i;
    }

    @Override
    public final wb4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}

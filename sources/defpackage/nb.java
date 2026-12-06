package defpackage;

import java.util.List;
public final class nb implements ia4 {
    public final int a;
    public final r48 d;
    public final ef1 e;
    public ka4 f;
    public long g;
    public boolean j;
    public boolean k;
    public boolean l;
    public final ob b = new ob(0, null, "audio/mp4a-latm", true);
    public final r48 c = new r48(2048);
    public int i = -1;
    public long h = -1;

    public nb(int i) {
        this.a = i;
        r48 r48Var = new r48(10);
        this.d = r48Var;
        byte[] bArr = r48Var.a;
        this.e = new ef1(bArr.length, bArr);
    }

    @Override
    public final int b(defpackage.ja4 r20, defpackage.z21 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nb.b(ja4, z21):int");
    }

    @Override
    public final boolean c(ja4 ja4Var) {
        hd3 hd3Var = (hd3) ja4Var;
        int g = g(hd3Var);
        int i = g;
        int i2 = 0;
        int i3 = 0;
        do {
            r48 r48Var = this.d;
            hd3Var.d(r48Var.a, 0, 2, false);
            r48Var.N(0);
            if ((r48Var.H() & 65526) == 65520) {
                i2++;
                if (i2 >= 4 && i3 > 188) {
                    return true;
                }
                hd3Var.d(r48Var.a, 0, 4, false);
                ef1 ef1Var = this.e;
                ef1Var.l(14);
                int f = ef1Var.f(13);
                if (f <= 6) {
                    i++;
                    hd3Var.f = 0;
                    hd3Var.a(i, false);
                } else {
                    hd3Var.a(f - 6, false);
                    i3 += f;
                }
            } else {
                i++;
                hd3Var.f = 0;
                hd3Var.a(i, false);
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
        ws5 ws5Var = ys5.b;
        return ig9.e;
    }

    @Override
    public final void f(ka4 ka4Var) {
        this.f = ka4Var;
        this.b.h(ka4Var, new eec(0, 1));
        ka4Var.B();
    }

    public final int g(hd3 hd3Var) {
        int i = 0;
        while (true) {
            r48 r48Var = this.d;
            hd3Var.d(r48Var.a, 0, 10, false);
            r48Var.N(0);
            if (r48Var.D() != 4801587) {
                break;
            }
            r48Var.O(3);
            int z = r48Var.z();
            i += z + 10;
            hd3Var.a(z, false);
        }
        hd3Var.f = 0;
        hd3Var.a(i, false);
        if (this.h == -1) {
            this.h = i;
        }
        return i;
    }

    @Override
    public final ia4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}

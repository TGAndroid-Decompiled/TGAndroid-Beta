package defpackage;

import java.util.List;
public final class ob implements rf4 {
    public final int a;
    public final pb b;
    public final yd8 c;
    public final yd8 d;
    public final bh1 e;
    public tf4 f;
    public long g;
    public long h;
    public int i;
    public boolean j;
    public boolean k;
    public boolean l;

    public ob(int i) {
        this.a = (i & 2) != 0 ? i | 1 : i;
        this.b = new pb(0, null, "audio/mp4a-latm", true);
        this.c = new yd8(2048);
        this.i = -1;
        this.h = -1L;
        yd8 yd8Var = new yd8(10);
        this.d = yd8Var;
        byte[] bArr = yd8Var.a;
        this.e = new bh1(bArr.length, bArr);
    }

    @Override
    public final int b(defpackage.sf4 r20, defpackage.u41 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ob.b(sf4, u41):int");
    }

    @Override
    public final boolean c(sf4 sf4Var) {
        vg3 vg3Var = (vg3) sf4Var;
        int g = g(vg3Var);
        int i = g;
        int i2 = 0;
        int i3 = 0;
        do {
            yd8 yd8Var = this.d;
            vg3Var.h(yd8Var.a, 0, 2, false);
            yd8Var.N(0);
            if ((yd8Var.H() & 65526) == 65520) {
                i2++;
                if (i2 >= 4 && i3 > 188) {
                    return true;
                }
                vg3Var.h(yd8Var.a, 0, 4, false);
                bh1 bh1Var = this.e;
                bh1Var.l(14);
                int f = bh1Var.f(13);
                if (f <= 6) {
                    i++;
                    vg3Var.f = 0;
                    vg3Var.a(i, false);
                } else {
                    vg3Var.a(f - 6, false);
                    i3 += f;
                }
            } else {
                i++;
                vg3Var.f = 0;
                vg3Var.a(i, false);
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
        zv4 zv4Var = x06.b;
        return zp9.e;
    }

    @Override
    public final void f(tf4 tf4Var) {
        this.f = tf4Var;
        this.b.g(tf4Var, new iqc(0, 1));
        tf4Var.Z();
    }

    public final int g(vg3 vg3Var) {
        int i = 0;
        while (true) {
            yd8 yd8Var = this.d;
            vg3Var.h(yd8Var.a, 0, 10, false);
            yd8Var.N(0);
            if (yd8Var.D() != 4801587) {
                break;
            }
            yd8Var.O(3);
            int z = yd8Var.z();
            i += z + 10;
            vg3Var.a(z, false);
        }
        vg3Var.f = 0;
        vg3Var.a(i, false);
        if (this.h == -1) {
            this.h = i;
        }
        return i;
    }

    @Override
    public final rf4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}

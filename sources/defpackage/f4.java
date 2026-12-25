package defpackage;

import java.util.List;
public final class f4 implements rf4 {
    public final g4 a = new g4("audio/ac3");
    public final yd8 b = new yd8(2786);
    public boolean c;

    @Override
    public final int b(sf4 sf4Var, u41 u41Var) {
        yd8 yd8Var = this.b;
        int read = ((vg3) sf4Var).read(yd8Var.a, 0, 2786);
        if (read == -1) {
            return -1;
        }
        yd8Var.N(0);
        yd8Var.M(read);
        boolean z = this.c;
        g4 g4Var = this.a;
        if (!z) {
            g4Var.o = 0L;
            this.c = true;
        }
        g4Var.a(yd8Var);
        return 0;
    }

    @Override
    public final boolean c(sf4 sf4Var) {
        vg3 vg3Var;
        int a;
        yd8 yd8Var = new yd8(10);
        int i = 0;
        while (true) {
            vg3Var = (vg3) sf4Var;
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
        int i2 = 0;
        int i3 = i;
        while (true) {
            vg3Var.h(yd8Var.a, 0, 6, false);
            yd8Var.N(0);
            if (yd8Var.H() != 2935) {
                vg3Var.f = 0;
                i3++;
                if (i3 - i >= 8192) {
                    break;
                }
                vg3Var.a(i3, false);
                i2 = 0;
            } else {
                i2++;
                if (i2 >= 4) {
                    return true;
                }
                byte[] bArr = yd8Var.a;
                if (bArr.length < 6) {
                    a = -1;
                } else if (((bArr[5] & 248) >> 3) > 10) {
                    a = ((((bArr[2] & 7) << 8) | (bArr[3] & 255)) + 1) << 1;
                } else {
                    byte b = bArr[4];
                    a = hk3.a((b & 192) >> 6, b & 63);
                }
                if (a == -1) {
                    break;
                }
                vg3Var.a(a - 6, false);
            }
        }
        return false;
    }

    @Override
    public final void d(long j, long j2) {
        this.c = false;
        this.a.c();
    }

    @Override
    public final List e() {
        zv4 zv4Var = x06.b;
        return zp9.e;
    }

    @Override
    public final void f(tf4 tf4Var) {
        this.a.g(tf4Var, new iqc(0, 1));
        tf4Var.Z();
        tf4Var.z1(new kf0(-9223372036854775807L));
    }

    @Override
    public final rf4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}

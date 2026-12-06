package defpackage;

import java.util.List;
public final class f4 implements ia4 {
    public final g4 a = new g4("audio/ac3");
    public final r48 b = new r48(2786);
    public boolean c;

    @Override
    public final int b(ja4 ja4Var, z21 z21Var) {
        r48 r48Var = this.b;
        int read = ((hd3) ja4Var).read(r48Var.a, 0, 2786);
        if (read == -1) {
            return -1;
        }
        r48Var.N(0);
        r48Var.M(read);
        boolean z = this.c;
        g4 g4Var = this.a;
        if (!z) {
            g4Var.o = 0L;
            this.c = true;
        }
        g4Var.b(r48Var);
        return 0;
    }

    @Override
    public final boolean c(ja4 ja4Var) {
        hd3 hd3Var;
        int a;
        r48 r48Var = new r48(10);
        int i = 0;
        while (true) {
            hd3Var = (hd3) ja4Var;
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
        int i2 = 0;
        int i3 = i;
        while (true) {
            hd3Var.d(r48Var.a, 0, 6, false);
            r48Var.N(0);
            if (r48Var.H() != 2935) {
                hd3Var.f = 0;
                i3++;
                if (i3 - i >= 8192) {
                    break;
                }
                hd3Var.a(i3, false);
                i2 = 0;
            } else {
                i2++;
                if (i2 >= 4) {
                    return true;
                }
                byte[] bArr = r48Var.a;
                if (bArr.length < 6) {
                    a = -1;
                } else if (((bArr[5] & 248) >> 3) > 10) {
                    a = ((((bArr[2] & 7) << 8) | (bArr[3] & 255)) + 1) << 1;
                } else {
                    byte b = bArr[4];
                    a = ag3.a((b & 192) >> 6, b & 63);
                }
                if (a == -1) {
                    break;
                }
                hd3Var.a(a - 6, false);
            }
        }
        return false;
    }

    @Override
    public final void d(long j, long j2) {
        this.c = false;
        this.a.d();
    }

    @Override
    public final List e() {
        ws5 ws5Var = ys5.b;
        return ig9.e;
    }

    @Override
    public final void f(ka4 ka4Var) {
        this.a.h(ka4Var, new eec(0, 1));
        ka4Var.B();
        ka4Var.l0(new td0(-9223372036854775807L));
    }

    @Override
    public final ia4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}

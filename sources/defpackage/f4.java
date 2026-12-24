package defpackage;

import java.util.List;
public final class f4 implements tf4 {
    public final g4 a = new g4("audio/ac3");
    public final ye8 b = new ye8(2786);
    public boolean c;

    @Override
    public final int b(uf4 uf4Var, w41 w41Var) {
        ye8 ye8Var = this.b;
        int read = ((xg3) uf4Var).read(ye8Var.a, 0, 2786);
        if (read == -1) {
            return -1;
        }
        ye8Var.N(0);
        ye8Var.M(read);
        boolean z = this.c;
        g4 g4Var = this.a;
        if (!z) {
            g4Var.o = 0L;
            this.c = true;
        }
        g4Var.a(ye8Var);
        return 0;
    }

    @Override
    public final boolean c(uf4 uf4Var) {
        xg3 xg3Var;
        int a;
        ye8 ye8Var = new ye8(10);
        int i = 0;
        while (true) {
            xg3Var = (xg3) uf4Var;
            xg3Var.h(ye8Var.a, 0, 10, false);
            ye8Var.N(0);
            if (ye8Var.D() != 4801587) {
                break;
            }
            ye8Var.O(3);
            int z = ye8Var.z();
            i += z + 10;
            xg3Var.a(z, false);
        }
        xg3Var.f = 0;
        xg3Var.a(i, false);
        int i2 = 0;
        int i3 = i;
        while (true) {
            xg3Var.h(ye8Var.a, 0, 6, false);
            ye8Var.N(0);
            if (ye8Var.H() != 2935) {
                xg3Var.f = 0;
                i3++;
                if (i3 - i >= 8192) {
                    break;
                }
                xg3Var.a(i3, false);
                i2 = 0;
            } else {
                i2++;
                if (i2 >= 4) {
                    return true;
                }
                byte[] bArr = ye8Var.a;
                if (bArr.length < 6) {
                    a = -1;
                } else if (((bArr[5] & 248) >> 3) > 10) {
                    a = ((((bArr[2] & 7) << 8) | (bArr[3] & 255)) + 1) << 1;
                } else {
                    byte b = bArr[4];
                    a = jk3.a((b & 192) >> 6, b & 63);
                }
                if (a == -1) {
                    break;
                }
                xg3Var.a(a - 6, false);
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
        bw4 bw4Var = b16.b;
        return zq9.e;
    }

    @Override
    public final void f(vf4 vf4Var) {
        this.a.g(vf4Var, new rrc(0, 1));
        vf4Var.a0();
        vf4Var.A1(new kf0(-9223372036854775807L));
    }

    @Override
    public final tf4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}

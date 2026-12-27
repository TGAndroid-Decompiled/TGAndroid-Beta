package defpackage;

import java.util.List;
public final class f4 implements mf4 {
    public final g4 a = new g4("audio/ac3");
    public final te8 b = new te8(2786);
    public boolean c;

    @Override
    public final int b(nf4 nf4Var, q41 q41Var) {
        te8 te8Var = this.b;
        int read = ((pg3) nf4Var).read(te8Var.a, 0, 2786);
        if (read == -1) {
            return -1;
        }
        te8Var.N(0);
        te8Var.M(read);
        boolean z = this.c;
        g4 g4Var = this.a;
        if (!z) {
            g4Var.o = 0L;
            this.c = true;
        }
        g4Var.a(te8Var);
        return 0;
    }

    @Override
    public final boolean c(nf4 nf4Var) {
        pg3 pg3Var;
        int a;
        te8 te8Var = new te8(10);
        int i = 0;
        while (true) {
            pg3Var = (pg3) nf4Var;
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
        int i2 = 0;
        int i3 = i;
        while (true) {
            pg3Var.e(te8Var.a, 0, 6, false);
            te8Var.N(0);
            if (te8Var.H() != 2935) {
                pg3Var.f = 0;
                i3++;
                if (i3 - i >= 8192) {
                    break;
                }
                pg3Var.a(i3, false);
                i2 = 0;
            } else {
                i2++;
                if (i2 >= 4) {
                    return true;
                }
                byte[] bArr = te8Var.a;
                if (bArr.length < 6) {
                    a = -1;
                } else if (((bArr[5] & 248) >> 3) > 10) {
                    a = ((((bArr[2] & 7) << 8) | (bArr[3] & 255)) + 1) << 1;
                } else {
                    byte b = bArr[4];
                    a = ak3.a((b & 192) >> 6, b & 63);
                }
                if (a == -1) {
                    break;
                }
                pg3Var.a(a - 6, false);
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
        vv4 vv4Var = t06.b;
        return tq9.e;
    }

    @Override
    public final void f(of4 of4Var) {
        this.a.g(of4Var, new vae(0, 1));
        of4Var.S();
        of4Var.F0(new if0(-9223372036854775807L));
    }

    @Override
    public final mf4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}

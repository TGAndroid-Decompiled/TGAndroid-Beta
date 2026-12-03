package defpackage;

import java.util.List;
public final class f4 implements ea4 {
    public final g4 a = new g4("audio/ac3");
    public final c38 b = new c38(2786);
    public boolean c;

    @Override
    public final int b(fa4 fa4Var, t21 t21Var) {
        c38 c38Var = this.b;
        int read = ((bd3) fa4Var).read(c38Var.a, 0, 2786);
        if (read == -1) {
            return -1;
        }
        c38Var.N(0);
        c38Var.M(read);
        boolean z = this.c;
        g4 g4Var = this.a;
        if (!z) {
            g4Var.o = 0L;
            this.c = true;
        }
        g4Var.b(c38Var);
        return 0;
    }

    @Override
    public final boolean c(fa4 fa4Var) {
        bd3 bd3Var;
        int a;
        c38 c38Var = new c38(10);
        int i = 0;
        while (true) {
            bd3Var = (bd3) fa4Var;
            bd3Var.d(c38Var.a, 0, 10, false);
            c38Var.N(0);
            if (c38Var.D() != 4801587) {
                break;
            }
            c38Var.O(3);
            int z = c38Var.z();
            i += z + 10;
            bd3Var.a(z, false);
        }
        bd3Var.f = 0;
        bd3Var.a(i, false);
        int i2 = 0;
        int i3 = i;
        while (true) {
            bd3Var.d(c38Var.a, 0, 6, false);
            c38Var.N(0);
            if (c38Var.H() != 2935) {
                bd3Var.f = 0;
                i3++;
                if (i3 - i >= 8192) {
                    break;
                }
                bd3Var.a(i3, false);
                i2 = 0;
            } else {
                i2++;
                if (i2 >= 4) {
                    return true;
                }
                byte[] bArr = c38Var.a;
                if (bArr.length < 6) {
                    a = -1;
                } else if (((bArr[5] & 248) >> 3) > 10) {
                    a = ((((bArr[2] & 7) << 8) | (bArr[3] & 255)) + 1) << 1;
                } else {
                    byte b = bArr[4];
                    a = uf3.a((b & 192) >> 6, b & 63);
                }
                if (a == -1) {
                    break;
                }
                bd3Var.a(a - 6, false);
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
        gs5 gs5Var = is5.b;
        return se9.e;
    }

    @Override
    public final void f(ga4 ga4Var) {
        this.a.h(ga4Var, new icc(0, 1));
        ga4Var.B();
        ga4Var.m0(new nd0(-9223372036854775807L));
    }

    @Override
    public final ea4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}

package defpackage;

import java.util.List;
public final class f4 implements ea4 {
    public final g4 a = new g4("audio/ac3");
    public final l48 b = new l48(2786);
    public boolean c;

    @Override
    public final int b(fa4 fa4Var, u21 u21Var) {
        l48 l48Var = this.b;
        int read = ((bd3) fa4Var).read(l48Var.a, 0, 2786);
        if (read == -1) {
            return -1;
        }
        l48Var.N(0);
        l48Var.M(read);
        boolean z = this.c;
        g4 g4Var = this.a;
        if (!z) {
            g4Var.o = 0L;
            this.c = true;
        }
        g4Var.b(l48Var);
        return 0;
    }

    @Override
    public final boolean c(fa4 fa4Var) {
        bd3 bd3Var;
        int a;
        l48 l48Var = new l48(10);
        int i = 0;
        while (true) {
            bd3Var = (bd3) fa4Var;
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
        int i2 = 0;
        int i3 = i;
        while (true) {
            bd3Var.d(l48Var.a, 0, 6, false);
            l48Var.N(0);
            if (l48Var.H() != 2935) {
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
                byte[] bArr = l48Var.a;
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
        ps5 ps5Var = rs5.b;
        return yf9.e;
    }

    @Override
    public final void f(ga4 ga4Var) {
        this.a.h(ga4Var, new ydc(0, 1));
        ga4Var.B();
        ga4Var.m0(new od0(-9223372036854775807L));
    }

    @Override
    public final ea4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}

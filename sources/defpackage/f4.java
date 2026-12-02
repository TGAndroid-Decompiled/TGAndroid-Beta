package defpackage;

import java.util.List;
public final class f4 implements fa4 {
    public final g4 a = new g4("audio/ac3");
    public final d38 b = new d38(2786);
    public boolean c;

    @Override
    public final int b(ga4 ga4Var, t21 t21Var) {
        d38 d38Var = this.b;
        int read = ((bd3) ga4Var).read(d38Var.a, 0, 2786);
        if (read == -1) {
            return -1;
        }
        d38Var.N(0);
        d38Var.M(read);
        boolean z = this.c;
        g4 g4Var = this.a;
        if (!z) {
            g4Var.o = 0L;
            this.c = true;
        }
        g4Var.b(d38Var);
        return 0;
    }

    @Override
    public final boolean c(ga4 ga4Var) {
        bd3 bd3Var;
        int a;
        d38 d38Var = new d38(10);
        int i = 0;
        while (true) {
            bd3Var = (bd3) ga4Var;
            bd3Var.d(d38Var.a, 0, 10, false);
            d38Var.N(0);
            if (d38Var.D() != 4801587) {
                break;
            }
            d38Var.O(3);
            int z = d38Var.z();
            i += z + 10;
            bd3Var.a(z, false);
        }
        bd3Var.f = 0;
        bd3Var.a(i, false);
        int i2 = 0;
        int i3 = i;
        while (true) {
            bd3Var.d(d38Var.a, 0, 6, false);
            d38Var.N(0);
            if (d38Var.H() != 2935) {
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
                byte[] bArr = d38Var.a;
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
        hs5 hs5Var = js5.b;
        return te9.e;
    }

    @Override
    public final void f(ha4 ha4Var) {
        this.a.h(ha4Var, new jcc(0, 1));
        ha4Var.B();
        ha4Var.m0(new nd0(-9223372036854775807L));
    }

    @Override
    public final fa4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}

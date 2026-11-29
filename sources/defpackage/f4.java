package defpackage;

import java.util.List;
public final class f4 implements h94 {
    public final g4 a = new g4("audio/ac3");
    public final n08 b = new n08(2786);
    public boolean c;

    @Override
    public final int b(i94 i94Var, v21 v21Var) {
        n08 n08Var = this.b;
        int read = ((kc3) i94Var).read(n08Var.a, 0, 2786);
        if (read == -1) {
            return -1;
        }
        n08Var.N(0);
        n08Var.M(read);
        boolean z = this.c;
        g4 g4Var = this.a;
        if (!z) {
            g4Var.o = 0L;
            this.c = true;
        }
        g4Var.b(n08Var);
        return 0;
    }

    @Override
    public final boolean c(i94 i94Var) {
        kc3 kc3Var;
        int a;
        n08 n08Var = new n08(10);
        int i = 0;
        while (true) {
            kc3Var = (kc3) i94Var;
            kc3Var.d(n08Var.a, 0, 10, false);
            n08Var.N(0);
            if (n08Var.D() != 4801587) {
                break;
            }
            n08Var.O(3);
            int z = n08Var.z();
            i += z + 10;
            kc3Var.a(z, false);
        }
        kc3Var.f = 0;
        kc3Var.a(i, false);
        int i2 = 0;
        int i3 = i;
        while (true) {
            kc3Var.d(n08Var.a, 0, 6, false);
            n08Var.N(0);
            if (n08Var.H() != 2935) {
                kc3Var.f = 0;
                i3++;
                if (i3 - i >= 8192) {
                    break;
                }
                kc3Var.a(i3, false);
                i2 = 0;
            } else {
                i2++;
                if (i2 >= 4) {
                    return true;
                }
                byte[] bArr = n08Var.a;
                if (bArr.length < 6) {
                    a = -1;
                } else if (((bArr[5] & 248) >> 3) > 10) {
                    a = ((((bArr[2] & 7) << 8) | (bArr[3] & 255)) + 1) << 1;
                } else {
                    byte b = bArr[4];
                    a = ef3.a((b & 192) >> 6, b & 63);
                }
                if (a == -1) {
                    break;
                }
                kc3Var.a(a - 6, false);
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
        iq5 iq5Var = kq5.b;
        return bc9.e;
    }

    @Override
    public final void f(j94 j94Var) {
        this.a.h(j94Var, new m9c(0, 1));
        j94Var.B();
        j94Var.m0(new qd0(-9223372036854775807L));
    }

    @Override
    public final h94 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}

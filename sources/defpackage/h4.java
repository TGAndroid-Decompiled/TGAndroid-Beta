package defpackage;

import java.util.List;
public final class h4 implements w94 {
    public final i4 a = new i4("audio/ac3");
    public final h48 b = new h48(2786);
    public boolean c;

    @Override
    public final int b(x94 x94Var, d31 d31Var) {
        h48 h48Var = this.b;
        int read = ((ec3) x94Var).read(h48Var.a, 0, 2786);
        if (read == -1) {
            return -1;
        }
        h48Var.N(0);
        h48Var.M(read);
        boolean z = this.c;
        i4 i4Var = this.a;
        if (!z) {
            i4Var.o = 0L;
            this.c = true;
        }
        i4Var.c(h48Var);
        return 0;
    }

    @Override
    public final boolean c(x94 x94Var) {
        ec3 ec3Var;
        int a;
        h48 h48Var = new h48(10);
        int i = 0;
        while (true) {
            ec3Var = (ec3) x94Var;
            ec3Var.f(h48Var.a, 0, 10, false);
            h48Var.N(0);
            if (h48Var.D() != 4801587) {
                break;
            }
            h48Var.O(3);
            int z = h48Var.z();
            i += z + 10;
            ec3Var.a(z, false);
        }
        ec3Var.f = 0;
        ec3Var.a(i, false);
        int i2 = 0;
        int i3 = i;
        while (true) {
            ec3Var.f(h48Var.a, 0, 6, false);
            h48Var.N(0);
            if (h48Var.H() != 2935) {
                ec3Var.f = 0;
                i3++;
                if (i3 - i >= 8192) {
                    break;
                }
                ec3Var.a(i3, false);
                i2 = 0;
            } else {
                i2++;
                if (i2 >= 4) {
                    return true;
                }
                byte[] bArr = h48Var.a;
                if (bArr.length < 6) {
                    a = -1;
                } else if (((bArr[5] & 248) >> 3) > 10) {
                    a = ((((bArr[2] & 7) << 8) | (bArr[3] & 255)) + 1) << 1;
                } else {
                    byte b = bArr[4];
                    a = pf3.a((b & 192) >> 6, b & 63);
                }
                if (a == -1) {
                    break;
                }
                ec3Var.a(a - 6, false);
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
        mp4 mp4Var = vr5.b;
        return wd9.e;
    }

    @Override
    public final void f(y94 y94Var) {
        this.a.h(y94Var, new mdf(0, 1));
        y94Var.O0();
        y94Var.S1(new ke0(-9223372036854775807L));
    }

    @Override
    public final w94 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}

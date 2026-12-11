package defpackage;

import java.util.List;
public final class f4 implements la4 {
    public final g4 a = new g4("audio/ac3");
    public final o58 b = new o58(2786);
    public boolean c;

    @Override
    public final int b(ma4 ma4Var, e31 e31Var) {
        o58 o58Var = this.b;
        int read = ((kd3) ma4Var).read(o58Var.a, 0, 2786);
        if (read == -1) {
            return -1;
        }
        o58Var.N(0);
        o58Var.M(read);
        boolean z = this.c;
        g4 g4Var = this.a;
        if (!z) {
            g4Var.o = 0L;
            this.c = true;
        }
        g4Var.b(o58Var);
        return 0;
    }

    @Override
    public final boolean c(ma4 ma4Var) {
        kd3 kd3Var;
        int a;
        o58 o58Var = new o58(10);
        int i = 0;
        while (true) {
            kd3Var = (kd3) ma4Var;
            kd3Var.d(o58Var.a, 0, 10, false);
            o58Var.N(0);
            if (o58Var.D() != 4801587) {
                break;
            }
            o58Var.O(3);
            int z = o58Var.z();
            i += z + 10;
            kd3Var.a(z, false);
        }
        kd3Var.f = 0;
        kd3Var.a(i, false);
        int i2 = 0;
        int i3 = i;
        while (true) {
            kd3Var.d(o58Var.a, 0, 6, false);
            o58Var.N(0);
            if (o58Var.H() != 2935) {
                kd3Var.f = 0;
                i3++;
                if (i3 - i >= 8192) {
                    break;
                }
                kd3Var.a(i3, false);
                i2 = 0;
            } else {
                i2++;
                if (i2 >= 4) {
                    return true;
                }
                byte[] bArr = o58Var.a;
                if (bArr.length < 6) {
                    a = -1;
                } else if (((bArr[5] & 248) >> 3) > 10) {
                    a = ((((bArr[2] & 7) << 8) | (bArr[3] & 255)) + 1) << 1;
                } else {
                    byte b = bArr[4];
                    a = dg3.a((b & 192) >> 6, b & 63);
                }
                if (a == -1) {
                    break;
                }
                kd3Var.a(a - 6, false);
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
        zt5 zt5Var = bu5.b;
        return dh9.e;
    }

    @Override
    public final void f(na4 na4Var) {
        this.a.h(na4Var, new tec(0, 1));
        na4Var.B();
        na4Var.Q0(new yd0(-9223372036854775807L));
    }

    @Override
    public final la4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}

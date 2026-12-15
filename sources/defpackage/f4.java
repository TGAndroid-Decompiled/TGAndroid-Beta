package defpackage;

import java.util.List;
public final class f4 implements za4 {
    public final g4 a = new g4("audio/ac3");
    public final p68 b = new p68(2786);
    public boolean c;

    @Override
    public final int b(ab4 ab4Var, e31 e31Var) {
        p68 p68Var = this.b;
        int read = ((yd3) ab4Var).read(p68Var.a, 0, 2786);
        if (read == -1) {
            return -1;
        }
        p68Var.N(0);
        p68Var.M(read);
        boolean z = this.c;
        g4 g4Var = this.a;
        if (!z) {
            g4Var.o = 0L;
            this.c = true;
        }
        g4Var.b(p68Var);
        return 0;
    }

    @Override
    public final boolean c(ab4 ab4Var) {
        yd3 yd3Var;
        int a;
        p68 p68Var = new p68(10);
        int i = 0;
        while (true) {
            yd3Var = (yd3) ab4Var;
            yd3Var.f(p68Var.a, 0, 10, false);
            p68Var.N(0);
            if (p68Var.D() != 4801587) {
                break;
            }
            p68Var.O(3);
            int z = p68Var.z();
            i += z + 10;
            yd3Var.a(z, false);
        }
        yd3Var.f = 0;
        yd3Var.a(i, false);
        int i2 = 0;
        int i3 = i;
        while (true) {
            yd3Var.f(p68Var.a, 0, 6, false);
            p68Var.N(0);
            if (p68Var.H() != 2935) {
                yd3Var.f = 0;
                i3++;
                if (i3 - i >= 8192) {
                    break;
                }
                yd3Var.a(i3, false);
                i2 = 0;
            } else {
                i2++;
                if (i2 >= 4) {
                    return true;
                }
                byte[] bArr = p68Var.a;
                if (bArr.length < 6) {
                    a = -1;
                } else if (((bArr[5] & 248) >> 3) > 10) {
                    a = ((((bArr[2] & 7) << 8) | (bArr[3] & 255)) + 1) << 1;
                } else {
                    byte b = bArr[4];
                    a = qg3.a((b & 192) >> 6, b & 63);
                }
                if (a == -1) {
                    break;
                }
                yd3Var.a(a - 6, false);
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
        uu5 uu5Var = wu5.b;
        return fi9.e;
    }

    @Override
    public final void f(bb4 bb4Var) {
        this.a.h(bb4Var, new mgc(0, 1));
        bb4Var.C();
        bb4Var.w0(new zd0(-9223372036854775807L));
    }

    @Override
    public final za4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}

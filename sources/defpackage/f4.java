package defpackage;

import java.util.List;
public final class f4 implements n84 {
    public final g4 a = new g4("audio/ac3");
    public final b08 b = new b08(2786);
    public boolean c;

    @Override
    public final int b(o84 o84Var, w11 w11Var) {
        b08 b08Var = this.b;
        int read = ((lb3) o84Var).read(b08Var.a, 0, 2786);
        if (read == -1) {
            return -1;
        }
        b08Var.N(0);
        b08Var.M(read);
        boolean z = this.c;
        g4 g4Var = this.a;
        if (!z) {
            g4Var.o = 0L;
            this.c = true;
        }
        g4Var.b(b08Var);
        return 0;
    }

    @Override
    public final boolean c(o84 o84Var) {
        lb3 lb3Var;
        int a;
        b08 b08Var = new b08(10);
        int i = 0;
        while (true) {
            lb3Var = (lb3) o84Var;
            lb3Var.d(b08Var.a, 0, 10, false);
            b08Var.N(0);
            if (b08Var.D() != 4801587) {
                break;
            }
            b08Var.O(3);
            int z = b08Var.z();
            i += z + 10;
            lb3Var.a(z, false);
        }
        lb3Var.f = 0;
        lb3Var.a(i, false);
        int i2 = 0;
        int i3 = i;
        while (true) {
            lb3Var.d(b08Var.a, 0, 6, false);
            b08Var.N(0);
            if (b08Var.H() != 2935) {
                lb3Var.f = 0;
                i3++;
                if (i3 - i >= 8192) {
                    break;
                }
                lb3Var.a(i3, false);
                i2 = 0;
            } else {
                i2++;
                if (i2 >= 4) {
                    return true;
                }
                byte[] bArr = b08Var.a;
                if (bArr.length < 6) {
                    a = -1;
                } else if (((bArr[5] & 248) >> 3) > 10) {
                    a = ((((bArr[2] & 7) << 8) | (bArr[3] & 255)) + 1) << 1;
                } else {
                    byte b = bArr[4];
                    a = de3.a((b & 192) >> 6, b & 63);
                }
                if (a == -1) {
                    break;
                }
                lb3Var.a(a - 6, false);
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
        mp5 mp5Var = op5.b;
        return rb9.e;
    }

    @Override
    public final void f(p84 p84Var) {
        this.a.h(p84Var, new b9c(0, 1));
        p84Var.D();
        p84Var.m0(new qc0(-9223372036854775807L));
    }

    @Override
    public final n84 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}

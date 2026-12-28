package defpackage;

import java.util.List;
public final class f4 implements wb4 {
    public final g4 a = new g4("audio/ac3");
    public final z68 b = new z68(2786);
    public boolean c;

    @Override
    public final int b(xb4 xb4Var, o31 o31Var) {
        z68 z68Var = this.b;
        int read = ((sd3) xb4Var).read(z68Var.a, 0, 2786);
        if (read == -1) {
            return -1;
        }
        z68Var.N(0);
        z68Var.M(read);
        boolean z = this.c;
        g4 g4Var = this.a;
        if (!z) {
            g4Var.o = 0L;
            this.c = true;
        }
        g4Var.e(z68Var);
        return 0;
    }

    @Override
    public final boolean c(xb4 xb4Var) {
        sd3 sd3Var;
        int a;
        z68 z68Var = new z68(10);
        int i = 0;
        while (true) {
            sd3Var = (sd3) xb4Var;
            sd3Var.i(z68Var.a, 0, 10, false);
            z68Var.N(0);
            if (z68Var.D() != 4801587) {
                break;
            }
            z68Var.O(3);
            int z = z68Var.z();
            i += z + 10;
            sd3Var.a(z, false);
        }
        sd3Var.f = 0;
        sd3Var.a(i, false);
        int i2 = 0;
        int i3 = i;
        while (true) {
            sd3Var.i(z68Var.a, 0, 6, false);
            z68Var.N(0);
            if (z68Var.H() != 2935) {
                sd3Var.f = 0;
                i3++;
                if (i3 - i >= 8192) {
                    break;
                }
                sd3Var.a(i3, false);
                i2 = 0;
            } else {
                i2++;
                if (i2 >= 4) {
                    return true;
                }
                byte[] bArr = z68Var.a;
                if (bArr.length < 6) {
                    a = -1;
                } else if (((bArr[5] & 248) >> 3) > 10) {
                    a = ((((bArr[2] & 7) << 8) | (bArr[3] & 255)) + 1) << 1;
                } else {
                    byte b = bArr[4];
                    a = fh3.a((b & 192) >> 6, b & 63);
                }
                if (a == -1) {
                    break;
                }
                sd3Var.a(a - 6, false);
            }
        }
        return false;
    }

    @Override
    public final void d(long j, long j2) {
        this.c = false;
        this.a.g();
    }

    @Override
    public final List e() {
        xr4 xr4Var = dv5.b;
        return oh9.e;
    }

    @Override
    public final void f(yb4 yb4Var) {
        this.a.k(yb4Var, new o1f(0, 1));
        yb4Var.n0();
        yb4Var.Z0(new pe0(-9223372036854775807L));
    }

    @Override
    public final wb4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}

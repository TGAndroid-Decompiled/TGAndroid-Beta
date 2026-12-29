package defpackage;

import java.util.List;
public final class f4 implements xb4 {
    public final g4 a = new g4("audio/ac3");
    public final r88 b = new r88(2786);
    public boolean c;

    @Override
    public final int b(yb4 yb4Var, p31 p31Var) {
        r88 r88Var = this.b;
        int read = ((td3) yb4Var).read(r88Var.a, 0, 2786);
        if (read == -1) {
            return -1;
        }
        r88Var.N(0);
        r88Var.M(read);
        boolean z = this.c;
        g4 g4Var = this.a;
        if (!z) {
            g4Var.o = 0L;
            this.c = true;
        }
        g4Var.e(r88Var);
        return 0;
    }

    @Override
    public final boolean c(yb4 yb4Var) {
        td3 td3Var;
        int a;
        r88 r88Var = new r88(10);
        int i = 0;
        while (true) {
            td3Var = (td3) yb4Var;
            td3Var.i(r88Var.a, 0, 10, false);
            r88Var.N(0);
            if (r88Var.D() != 4801587) {
                break;
            }
            r88Var.O(3);
            int z = r88Var.z();
            i += z + 10;
            td3Var.a(z, false);
        }
        td3Var.f = 0;
        td3Var.a(i, false);
        int i2 = 0;
        int i3 = i;
        while (true) {
            td3Var.i(r88Var.a, 0, 6, false);
            r88Var.N(0);
            if (r88Var.H() != 2935) {
                td3Var.f = 0;
                i3++;
                if (i3 - i >= 8192) {
                    break;
                }
                td3Var.a(i3, false);
                i2 = 0;
            } else {
                i2++;
                if (i2 >= 4) {
                    return true;
                }
                byte[] bArr = r88Var.a;
                if (bArr.length < 6) {
                    a = -1;
                } else if (((bArr[5] & 248) >> 3) > 10) {
                    a = ((((bArr[2] & 7) << 8) | (bArr[3] & 255)) + 1) << 1;
                } else {
                    byte b = bArr[4];
                    a = gh3.a((b & 192) >> 6, b & 63);
                }
                if (a == -1) {
                    break;
                }
                td3Var.a(a - 6, false);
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
        yr4 yr4Var = fv5.b;
        return gj9.e;
    }

    @Override
    public final void f(zb4 zb4Var) {
        this.a.k(zb4Var, new g5f(0, 1));
        zb4Var.z0();
        zb4Var.h1(new pe0(-9223372036854775807L));
    }

    @Override
    public final xb4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}

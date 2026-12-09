package defpackage;

import java.util.List;
public final class f4 implements ma4 {
    public final g4 a = new g4("audio/ac3");
    public final z58 b = new z58(2786);
    public boolean c;

    @Override
    public final int b(na4 na4Var, e31 e31Var) {
        z58 z58Var = this.b;
        int read = ((md3) na4Var).read(z58Var.a, 0, 2786);
        if (read == -1) {
            return -1;
        }
        z58Var.N(0);
        z58Var.M(read);
        boolean z = this.c;
        g4 g4Var = this.a;
        if (!z) {
            g4Var.o = 0L;
            this.c = true;
        }
        g4Var.b(z58Var);
        return 0;
    }

    @Override
    public final boolean c(na4 na4Var) {
        md3 md3Var;
        int a;
        z58 z58Var = new z58(10);
        int i = 0;
        while (true) {
            md3Var = (md3) na4Var;
            md3Var.d(z58Var.a, 0, 10, false);
            z58Var.N(0);
            if (z58Var.D() != 4801587) {
                break;
            }
            z58Var.O(3);
            int z = z58Var.z();
            i += z + 10;
            md3Var.a(z, false);
        }
        md3Var.f = 0;
        md3Var.a(i, false);
        int i2 = 0;
        int i3 = i;
        while (true) {
            md3Var.d(z58Var.a, 0, 6, false);
            z58Var.N(0);
            if (z58Var.H() != 2935) {
                md3Var.f = 0;
                i3++;
                if (i3 - i >= 8192) {
                    break;
                }
                md3Var.a(i3, false);
                i2 = 0;
            } else {
                i2++;
                if (i2 >= 4) {
                    return true;
                }
                byte[] bArr = z58Var.a;
                if (bArr.length < 6) {
                    a = -1;
                } else if (((bArr[5] & 248) >> 3) > 10) {
                    a = ((((bArr[2] & 7) << 8) | (bArr[3] & 255)) + 1) << 1;
                } else {
                    byte b = bArr[4];
                    a = eg3.a((b & 192) >> 6, b & 63);
                }
                if (a == -1) {
                    break;
                }
                md3Var.a(a - 6, false);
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
        au5 au5Var = cu5.b;
        return mh9.e;
    }

    @Override
    public final void f(oa4 oa4Var) {
        this.a.h(oa4Var, new yec(0, 1));
        oa4Var.A();
        oa4Var.x0(new yd0(-9223372036854775807L));
    }

    @Override
    public final ma4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}

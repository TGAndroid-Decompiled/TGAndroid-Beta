package defpackage;

import java.util.List;
public final class f4 implements cb4 {
    public final g4 a = new g4("audio/ac3");
    public final t68 b = new t68(2786);
    public boolean c;

    @Override
    public final int b(db4 db4Var, e31 e31Var) {
        t68 t68Var = this.b;
        int read = ((yd3) db4Var).read(t68Var.a, 0, 2786);
        if (read == -1) {
            return -1;
        }
        t68Var.N(0);
        t68Var.M(read);
        boolean z = this.c;
        g4 g4Var = this.a;
        if (!z) {
            g4Var.o = 0L;
            this.c = true;
        }
        g4Var.b(t68Var);
        return 0;
    }

    @Override
    public final boolean c(db4 db4Var) {
        yd3 yd3Var;
        int a;
        t68 t68Var = new t68(10);
        int i = 0;
        while (true) {
            yd3Var = (yd3) db4Var;
            yd3Var.f(t68Var.a, 0, 10, false);
            t68Var.N(0);
            if (t68Var.D() != 4801587) {
                break;
            }
            t68Var.O(3);
            int z = t68Var.z();
            i += z + 10;
            yd3Var.a(z, false);
        }
        yd3Var.f = 0;
        yd3Var.a(i, false);
        int i2 = 0;
        int i3 = i;
        while (true) {
            yd3Var.f(t68Var.a, 0, 6, false);
            t68Var.N(0);
            if (t68Var.H() != 2935) {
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
                byte[] bArr = t68Var.a;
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
        xu5 xu5Var = zu5.b;
        return ji9.e;
    }

    @Override
    public final void f(eb4 eb4Var) {
        this.a.h(eb4Var, new vgc(0, 1));
        eb4Var.C();
        eb4Var.w0(new zd0(-9223372036854775807L));
    }

    @Override
    public final cb4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}

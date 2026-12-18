package defpackage;

import java.util.List;
public final class f4 implements pe4 {
    public final g4 a = new g4("audio/ac3");
    public final jd8 b = new jd8(2786);
    public boolean c;

    @Override
    public final int b(qe4 qe4Var, w31 w31Var) {
        jd8 jd8Var = this.b;
        int read = ((tf3) qe4Var).read(jd8Var.a, 0, 2786);
        if (read == -1) {
            return -1;
        }
        jd8Var.N(0);
        jd8Var.M(read);
        boolean z = this.c;
        g4 g4Var = this.a;
        if (!z) {
            g4Var.o = 0L;
            this.c = true;
        }
        g4Var.b(jd8Var);
        return 0;
    }

    @Override
    public final boolean c(qe4 qe4Var) {
        tf3 tf3Var;
        int a;
        jd8 jd8Var = new jd8(10);
        int i = 0;
        while (true) {
            tf3Var = (tf3) qe4Var;
            tf3Var.l(jd8Var.a, 0, 10, false);
            jd8Var.N(0);
            if (jd8Var.D() != 4801587) {
                break;
            }
            jd8Var.O(3);
            int z = jd8Var.z();
            i += z + 10;
            tf3Var.a(z, false);
        }
        tf3Var.f = 0;
        tf3Var.a(i, false);
        int i2 = 0;
        int i3 = i;
        while (true) {
            tf3Var.l(jd8Var.a, 0, 6, false);
            jd8Var.N(0);
            if (jd8Var.H() != 2935) {
                tf3Var.f = 0;
                i3++;
                if (i3 - i >= 8192) {
                    break;
                }
                tf3Var.a(i3, false);
                i2 = 0;
            } else {
                i2++;
                if (i2 >= 4) {
                    return true;
                }
                byte[] bArr = jd8Var.a;
                if (bArr.length < 6) {
                    a = -1;
                } else if (((bArr[5] & 248) >> 3) > 10) {
                    a = ((((bArr[2] & 7) << 8) | (bArr[3] & 255)) + 1) << 1;
                } else {
                    byte b = bArr[4];
                    a = ej3.a((b & 192) >> 6, b & 63);
                }
                if (a == -1) {
                    break;
                }
                tf3Var.a(a - 6, false);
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
        xu4 xu4Var = uz5.b;
        return hp9.e;
    }

    @Override
    public final void f(re4 re4Var) {
        this.a.h(re4Var, new mpc(0, 1));
        re4Var.E0();
        re4Var.S1(new ke0(-9223372036854775807L));
    }

    @Override
    public final pe4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}

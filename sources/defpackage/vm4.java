package defpackage;
public final class vm4 {
    public final ij0 a;
    public final mj0 b;
    public jj0 c;
    public final int d;

    public vm4(kj0 kj0Var, mj0 mj0Var, long j, long j2, long j3, long j4, long j5, int i) {
        this.b = mj0Var;
        this.d = i;
        this.a = new ij0(kj0Var, j, j2, j3, j4, j5);
    }

    public static int b(int i, byte[] bArr) {
        return ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8) | (bArr[i + 3] & 255);
    }

    public static int c(bd3 bd3Var, long j, t21 t21Var) {
        if (j == bd3Var.d) {
            return 0;
        }
        t21Var.a = j;
        return 1;
    }

    public final int a(bd3 bd3Var, t21 t21Var) {
        boolean z;
        while (true) {
            jj0 jj0Var = this.c;
            jj0Var.getClass();
            long j = jj0Var.f;
            long j2 = jj0Var.g;
            long j3 = jj0Var.h;
            int i = ((j2 - j) > this.d ? 1 : ((j2 - j) == this.d ? 0 : -1));
            mj0 mj0Var = this.b;
            if (i <= 0) {
                this.c = null;
                mj0Var.d();
                return c(bd3Var, j, t21Var);
            }
            long j4 = j3 - bd3Var.d;
            if (j4 >= 0 && j4 <= 262144) {
                bd3Var.l((int) j4, false);
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                return c(bd3Var, j3, t21Var);
            }
            bd3Var.f = 0;
            lj0 b = mj0Var.b(bd3Var, jj0Var.b);
            int i2 = b.a;
            long j5 = b.b;
            long j6 = b.c;
            if (i2 != -3) {
                if (i2 != -2) {
                    if (i2 != -1) {
                        if (i2 == 0) {
                            long j7 = j6 - bd3Var.d;
                            if (j7 >= 0 && j7 <= 262144) {
                                bd3Var.l((int) j7, false);
                            }
                            this.c = null;
                            mj0Var.d();
                            return c(bd3Var, j6, t21Var);
                        }
                        jnb.g("Invalid case");
                        return 0;
                    }
                    jj0Var.e = j5;
                    jj0Var.g = j6;
                    jj0Var.h = jj0.a(jj0Var.b, jj0Var.d, j5, jj0Var.f, j6, jj0Var.c);
                } else {
                    jj0Var.d = j5;
                    jj0Var.f = j6;
                    jj0Var.h = jj0.a(jj0Var.b, j5, jj0Var.e, j6, jj0Var.g, jj0Var.c);
                }
            } else {
                this.c = null;
                mj0Var.d();
                return c(bd3Var, j3, t21Var);
            }
        }
    }

    public final void d(long j) {
        jj0 jj0Var = this.c;
        if (jj0Var != null && jj0Var.a == j) {
            return;
        }
        ij0 ij0Var = this.a;
        this.c = new jj0(j, ij0Var.a.d(j), ij0Var.c, ij0Var.d, ij0Var.e, ij0Var.f);
    }
}

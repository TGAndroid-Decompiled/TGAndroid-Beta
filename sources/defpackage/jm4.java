package defpackage;
public final class jm4 {
    public final ck0 a;
    public final gk0 b;
    public dk0 c;
    public final int d;

    public jm4(ek0 ek0Var, gk0 gk0Var, long j, long j2, long j3, long j4, long j5, int i) {
        this.b = gk0Var;
        this.d = i;
        this.a = new ck0(ek0Var, j, j2, j3, j4, j5);
    }

    public static int b(int i, byte[] bArr) {
        return ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8) | (bArr[i + 3] & 255);
    }

    public static int c(ec3 ec3Var, long j, d31 d31Var) {
        if (j == ec3Var.d) {
            return 0;
        }
        d31Var.a = j;
        return 1;
    }

    public final int a(ec3 ec3Var, d31 d31Var) {
        boolean z;
        while (true) {
            dk0 dk0Var = this.c;
            dk0Var.getClass();
            long j = dk0Var.f;
            long j2 = dk0Var.g;
            long j3 = dk0Var.h;
            int i = ((j2 - j) > this.d ? 1 : ((j2 - j) == this.d ? 0 : -1));
            gk0 gk0Var = this.b;
            if (i <= 0) {
                this.c = null;
                gk0Var.c();
                return c(ec3Var, j, d31Var);
            }
            long j4 = j3 - ec3Var.d;
            if (j4 >= 0 && j4 <= 262144) {
                ec3Var.j((int) j4, false);
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                return c(ec3Var, j3, d31Var);
            }
            ec3Var.f = 0;
            fk0 b = gk0Var.b(ec3Var, dk0Var.b);
            int i2 = b.a;
            long j5 = b.b;
            long j6 = b.c;
            if (i2 != -3) {
                if (i2 != -2) {
                    if (i2 != -1) {
                        if (i2 == 0) {
                            long j7 = j6 - ec3Var.d;
                            if (j7 >= 0 && j7 <= 262144) {
                                ec3Var.j((int) j7, false);
                            }
                            this.c = null;
                            gk0Var.c();
                            return c(ec3Var, j6, d31Var);
                        }
                        une.b("Invalid case");
                        return 0;
                    }
                    dk0Var.e = j5;
                    dk0Var.g = j6;
                    dk0Var.h = dk0.a(dk0Var.b, dk0Var.d, j5, dk0Var.f, j6, dk0Var.c);
                } else {
                    dk0Var.d = j5;
                    dk0Var.f = j6;
                    dk0Var.h = dk0.a(dk0Var.b, j5, dk0Var.e, j6, dk0Var.g, dk0Var.c);
                }
            } else {
                this.c = null;
                gk0Var.c();
                return c(ec3Var, j3, d31Var);
            }
        }
    }

    public final void d(long j) {
        dk0 dk0Var = this.c;
        if (dk0Var != null && dk0Var.a == j) {
            return;
        }
        ck0 ck0Var = this.a;
        this.c = new dk0(j, ck0Var.a.h(j), ck0Var.c, ck0Var.d, ck0Var.e, ck0Var.f);
    }
}

package defpackage;
public final class tr4 {
    public final fk0 a;
    public final jk0 b;
    public gk0 c;
    public final int d;

    public tr4(hk0 hk0Var, jk0 jk0Var, long j, long j2, long j3, long j4, long j5, int i) {
        this.b = jk0Var;
        this.d = i;
        this.a = new fk0(hk0Var, j, j2, j3, j4, j5);
    }

    public static int b(int i, byte[] bArr) {
        return ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8) | (bArr[i + 3] & 255);
    }

    public static int c(tf3 tf3Var, long j, w31 w31Var) {
        if (j == tf3Var.d) {
            return 0;
        }
        w31Var.a = j;
        return 1;
    }

    public final int a(tf3 tf3Var, w31 w31Var) {
        boolean z;
        while (true) {
            gk0 gk0Var = this.c;
            gk0Var.getClass();
            long j = gk0Var.f;
            long j2 = gk0Var.g;
            long j3 = gk0Var.h;
            int i = ((j2 - j) > this.d ? 1 : ((j2 - j) == this.d ? 0 : -1));
            jk0 jk0Var = this.b;
            if (i <= 0) {
                this.c = null;
                jk0Var.e();
                return c(tf3Var, j, w31Var);
            }
            long j4 = j3 - tf3Var.d;
            if (j4 >= 0 && j4 <= 262144) {
                tf3Var.h((int) j4, false);
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                return c(tf3Var, j3, w31Var);
            }
            tf3Var.f = 0;
            ik0 c = jk0Var.c(tf3Var, gk0Var.b);
            int i2 = c.a;
            long j5 = c.b;
            long j6 = c.c;
            if (i2 != -3) {
                if (i2 != -2) {
                    if (i2 != -1) {
                        if (i2 == 0) {
                            long j7 = j6 - tf3Var.d;
                            if (j7 >= 0 && j7 <= 262144) {
                                tf3Var.h((int) j7, false);
                            }
                            this.c = null;
                            jk0Var.e();
                            return c(tf3Var, j6, w31Var);
                        }
                        wzb.b("Invalid case");
                        return 0;
                    }
                    gk0Var.e = j5;
                    gk0Var.g = j6;
                    gk0Var.h = gk0.a(gk0Var.b, gk0Var.d, j5, gk0Var.f, j6, gk0Var.c);
                } else {
                    gk0Var.d = j5;
                    gk0Var.f = j6;
                    gk0Var.h = gk0.a(gk0Var.b, j5, gk0Var.e, j6, gk0Var.g, gk0Var.c);
                }
            } else {
                this.c = null;
                jk0Var.e();
                return c(tf3Var, j3, w31Var);
            }
        }
    }

    public final void d(long j) {
        gk0 gk0Var = this.c;
        if (gk0Var != null && gk0Var.a == j) {
            return;
        }
        fk0 fk0Var = this.a;
        this.c = new gk0(j, fk0Var.a.c(j), fk0Var.c, fk0Var.d, fk0Var.e, fk0Var.f);
    }
}

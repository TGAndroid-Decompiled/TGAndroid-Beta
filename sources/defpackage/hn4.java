package defpackage;
public final class hn4 {
    public final oj0 a;
    public final sj0 b;
    public pj0 c;
    public final int d;

    public hn4(qj0 qj0Var, sj0 sj0Var, long j, long j2, long j3, long j4, long j5, int i) {
        this.b = sj0Var;
        this.d = i;
        this.a = new oj0(qj0Var, j, j2, j3, j4, j5);
    }

    public static int b(int i, byte[] bArr) {
        return ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8) | (bArr[i + 3] & 255);
    }

    public static int c(hd3 hd3Var, long j, z21 z21Var) {
        if (j == hd3Var.d) {
            return 0;
        }
        z21Var.a = j;
        return 1;
    }

    public final int a(hd3 hd3Var, z21 z21Var) {
        boolean z;
        while (true) {
            pj0 pj0Var = this.c;
            pj0Var.getClass();
            long j = pj0Var.f;
            long j2 = pj0Var.g;
            long j3 = pj0Var.h;
            int i = ((j2 - j) > this.d ? 1 : ((j2 - j) == this.d ? 0 : -1));
            sj0 sj0Var = this.b;
            if (i <= 0) {
                this.c = null;
                sj0Var.c();
                return c(hd3Var, j, z21Var);
            }
            long j4 = j3 - hd3Var.d;
            if (j4 >= 0 && j4 <= 262144) {
                hd3Var.l((int) j4, false);
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                return c(hd3Var, j3, z21Var);
            }
            hd3Var.f = 0;
            rj0 b = sj0Var.b(hd3Var, pj0Var.b);
            int i2 = b.a;
            long j5 = b.b;
            long j6 = b.c;
            if (i2 != -3) {
                if (i2 != -2) {
                    if (i2 != -1) {
                        if (i2 == 0) {
                            long j7 = j6 - hd3Var.d;
                            if (j7 >= 0 && j7 <= 262144) {
                                hd3Var.l((int) j7, false);
                            }
                            this.c = null;
                            sj0Var.c();
                            return c(hd3Var, j6, z21Var);
                        }
                        fpb.c("Invalid case");
                        return 0;
                    }
                    pj0Var.e = j5;
                    pj0Var.g = j6;
                    pj0Var.h = pj0.a(pj0Var.b, pj0Var.d, j5, pj0Var.f, j6, pj0Var.c);
                } else {
                    pj0Var.d = j5;
                    pj0Var.f = j6;
                    pj0Var.h = pj0.a(pj0Var.b, j5, pj0Var.e, j6, pj0Var.g, pj0Var.c);
                }
            } else {
                this.c = null;
                sj0Var.c();
                return c(hd3Var, j3, z21Var);
            }
        }
    }

    public final void d(long j) {
        pj0 pj0Var = this.c;
        if (pj0Var != null && pj0Var.a == j) {
            return;
        }
        oj0 oj0Var = this.a;
        this.c = new pj0(j, oj0Var.a.c(j), oj0Var.c, oj0Var.d, oj0Var.e, oj0Var.f);
    }
}

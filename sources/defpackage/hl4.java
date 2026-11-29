package defpackage;
public final class hl4 {
    public final kj0 a;
    public final oj0 b;
    public lj0 c;
    public final int d;

    public hl4(mj0 mj0Var, oj0 oj0Var, long j, long j2, long j3, long j4, long j5, int i) {
        this.b = oj0Var;
        this.d = i;
        this.a = new kj0(mj0Var, j, j2, j3, j4, j5);
    }

    public static int b(int i, byte[] bArr) {
        return ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8) | (bArr[i + 3] & 255);
    }

    public static int c(kc3 kc3Var, long j, v21 v21Var) {
        if (j == kc3Var.d) {
            return 0;
        }
        v21Var.a = j;
        return 1;
    }

    public final int a(kc3 kc3Var, v21 v21Var) {
        boolean z;
        while (true) {
            lj0 lj0Var = this.c;
            lj0Var.getClass();
            long j = lj0Var.f;
            long j2 = lj0Var.g;
            long j3 = lj0Var.h;
            int i = ((j2 - j) > this.d ? 1 : ((j2 - j) == this.d ? 0 : -1));
            oj0 oj0Var = this.b;
            if (i <= 0) {
                this.c = null;
                oj0Var.c();
                return c(kc3Var, j, v21Var);
            }
            long j4 = j3 - kc3Var.d;
            if (j4 >= 0 && j4 <= 262144) {
                kc3Var.m((int) j4, false);
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                return c(kc3Var, j3, v21Var);
            }
            kc3Var.f = 0;
            nj0 b = oj0Var.b(kc3Var, lj0Var.b);
            int i2 = b.a;
            long j5 = b.b;
            long j6 = b.c;
            if (i2 != -3) {
                if (i2 != -2) {
                    if (i2 != -1) {
                        if (i2 == 0) {
                            long j7 = j6 - kc3Var.d;
                            if (j7 >= 0 && j7 <= 262144) {
                                kc3Var.m((int) j7, false);
                            }
                            this.c = null;
                            oj0Var.c();
                            return c(kc3Var, j6, v21Var);
                        }
                        okb.g("Invalid case");
                        return 0;
                    }
                    lj0Var.e = j5;
                    lj0Var.g = j6;
                    lj0Var.h = lj0.a(lj0Var.b, lj0Var.d, j5, lj0Var.f, j6, lj0Var.c);
                } else {
                    lj0Var.d = j5;
                    lj0Var.f = j6;
                    lj0Var.h = lj0.a(lj0Var.b, j5, lj0Var.e, j6, lj0Var.g, lj0Var.c);
                }
            } else {
                this.c = null;
                oj0Var.c();
                return c(kc3Var, j3, v21Var);
            }
        }
    }

    public final void d(long j) {
        lj0 lj0Var = this.c;
        if (lj0Var != null && lj0Var.a == j) {
            return;
        }
        kj0 kj0Var = this.a;
        this.c = new lj0(j, kj0Var.a.c(j), kj0Var.c, kj0Var.d, kj0Var.e, kj0Var.f);
    }
}

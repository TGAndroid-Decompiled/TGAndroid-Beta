package defpackage;
public final class ao4 {
    public final uj0 a;
    public final yj0 b;
    public vj0 c;
    public final int d;

    public ao4(wj0 wj0Var, yj0 yj0Var, long j, long j2, long j3, long j4, long j5, int i) {
        this.b = yj0Var;
        this.d = i;
        this.a = new uj0(wj0Var, j, j2, j3, j4, j5);
    }

    public static int b(int i, byte[] bArr) {
        return ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8) | (bArr[i + 3] & 255);
    }

    public static int c(yd3 yd3Var, long j, e31 e31Var) {
        if (j == yd3Var.d) {
            return 0;
        }
        e31Var.a = j;
        return 1;
    }

    public final int a(yd3 yd3Var, e31 e31Var) {
        boolean z;
        while (true) {
            vj0 vj0Var = this.c;
            vj0Var.getClass();
            long j = vj0Var.f;
            long j2 = vj0Var.g;
            long j3 = vj0Var.h;
            int i = ((j2 - j) > this.d ? 1 : ((j2 - j) == this.d ? 0 : -1));
            yj0 yj0Var = this.b;
            if (i <= 0) {
                this.c = null;
                yj0Var.d();
                return c(yd3Var, j, e31Var);
            }
            long j4 = j3 - yd3Var.d;
            if (j4 >= 0 && j4 <= 262144) {
                yd3Var.l((int) j4, false);
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                return c(yd3Var, j3, e31Var);
            }
            yd3Var.f = 0;
            xj0 b = yj0Var.b(yd3Var, vj0Var.b);
            int i2 = b.a;
            long j5 = b.b;
            long j6 = b.c;
            if (i2 != -3) {
                if (i2 != -2) {
                    if (i2 != -1) {
                        if (i2 == 0) {
                            long j7 = j6 - yd3Var.d;
                            if (j7 >= 0 && j7 <= 262144) {
                                yd3Var.l((int) j7, false);
                            }
                            this.c = null;
                            yj0Var.d();
                            return c(yd3Var, j6, e31Var);
                        }
                        prb.b("Invalid case");
                        return 0;
                    }
                    vj0Var.e = j5;
                    vj0Var.g = j6;
                    vj0Var.h = vj0.a(vj0Var.b, vj0Var.d, j5, vj0Var.f, j6, vj0Var.c);
                } else {
                    vj0Var.d = j5;
                    vj0Var.f = j6;
                    vj0Var.h = vj0.a(vj0Var.b, j5, vj0Var.e, j6, vj0Var.g, vj0Var.c);
                }
            } else {
                this.c = null;
                yj0Var.d();
                return c(yd3Var, j3, e31Var);
            }
        }
    }

    public final void d(long j) {
        vj0 vj0Var = this.c;
        if (vj0Var != null && vj0Var.a == j) {
            return;
        }
        uj0 uj0Var = this.a;
        this.c = new vj0(j, uj0Var.a.d(j), uj0Var.c, uj0Var.d, uj0Var.e, uj0Var.f);
    }
}

package defpackage;
public final class bm4 {
    public final vi0 a;
    public final zi0 b;
    public wi0 c;
    public final int d;

    public bm4(xi0 xi0Var, zi0 zi0Var, long j, long j2, long j3, long j4, long j5, int i) {
        this.b = zi0Var;
        this.d = i;
        this.a = new vi0(xi0Var, j, j2, j3, j4, j5);
    }

    public static int b(int i, byte[] bArr) {
        return ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8) | (bArr[i + 3] & 255);
    }

    public static int c(ic3 ic3Var, long j, h21 h21Var) {
        if (j == ic3Var.d) {
            return 0;
        }
        h21Var.a = j;
        return 1;
    }

    public final int a(ic3 ic3Var, h21 h21Var) {
        boolean z;
        while (true) {
            wi0 wi0Var = this.c;
            wi0Var.getClass();
            long j = wi0Var.f;
            long j2 = wi0Var.g;
            long j3 = wi0Var.h;
            int i = ((j2 - j) > this.d ? 1 : ((j2 - j) == this.d ? 0 : -1));
            zi0 zi0Var = this.b;
            if (i <= 0) {
                this.c = null;
                zi0Var.c();
                return c(ic3Var, j, h21Var);
            }
            long j4 = j3 - ic3Var.d;
            if (j4 >= 0 && j4 <= 262144) {
                ic3Var.l((int) j4, false);
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                return c(ic3Var, j3, h21Var);
            }
            ic3Var.f = 0;
            yi0 b = zi0Var.b(ic3Var, wi0Var.b);
            int i2 = b.a;
            long j5 = b.b;
            long j6 = b.c;
            if (i2 != -3) {
                if (i2 != -2) {
                    if (i2 != -1) {
                        if (i2 == 0) {
                            long j7 = j6 - ic3Var.d;
                            if (j7 >= 0 && j7 <= 262144) {
                                ic3Var.l((int) j7, false);
                            }
                            this.c = null;
                            zi0Var.c();
                            return c(ic3Var, j6, h21Var);
                        }
                        rmb.g("Invalid case");
                        return 0;
                    }
                    wi0Var.e = j5;
                    wi0Var.g = j6;
                    wi0Var.h = wi0.a(wi0Var.b, wi0Var.d, j5, wi0Var.f, j6, wi0Var.c);
                } else {
                    wi0Var.d = j5;
                    wi0Var.f = j6;
                    wi0Var.h = wi0.a(wi0Var.b, j5, wi0Var.e, j6, wi0Var.g, wi0Var.c);
                }
            } else {
                this.c = null;
                zi0Var.c();
                return c(ic3Var, j3, h21Var);
            }
        }
    }

    public final void d(long j) {
        wi0 wi0Var = this.c;
        if (wi0Var != null && wi0Var.a == j) {
            return;
        }
        vi0 vi0Var = this.a;
        this.c = new wi0(j, vi0Var.a.d(j), vi0Var.c, vi0Var.d, vi0Var.e, vi0Var.f);
    }
}

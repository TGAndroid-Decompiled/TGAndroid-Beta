package defpackage;
public final class rs4 {
    public final cl0 a;
    public final gl0 b;
    public dl0 c;
    public final int d;

    public rs4(el0 el0Var, gl0 gl0Var, long j, long j2, long j3, long j4, long j5, int i) {
        this.b = gl0Var;
        this.d = i;
        this.a = new cl0(el0Var, j, j2, j3, j4, j5);
    }

    public static int b(int i, byte[] bArr) {
        return ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8) | (bArr[i + 3] & 255);
    }

    public static int c(pg3 pg3Var, long j, q41 q41Var) {
        if (j == pg3Var.d) {
            return 0;
        }
        q41Var.a = j;
        return 1;
    }

    public final int a(pg3 pg3Var, q41 q41Var) {
        boolean z;
        while (true) {
            dl0 dl0Var = this.c;
            dl0Var.getClass();
            long j = dl0Var.f;
            long j2 = dl0Var.g;
            long j3 = dl0Var.h;
            int i = ((j2 - j) > this.d ? 1 : ((j2 - j) == this.d ? 0 : -1));
            gl0 gl0Var = this.b;
            if (i <= 0) {
                this.c = null;
                gl0Var.c();
                return c(pg3Var, j, q41Var);
            }
            long j4 = j3 - pg3Var.d;
            if (j4 >= 0 && j4 <= 262144) {
                pg3Var.j((int) j4, false);
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                return c(pg3Var, j3, q41Var);
            }
            pg3Var.f = 0;
            fl0 b = gl0Var.b(pg3Var, dl0Var.b);
            int i2 = b.a;
            long j5 = b.b;
            long j6 = b.c;
            if (i2 != -3) {
                if (i2 != -2) {
                    if (i2 != -1) {
                        if (i2 == 0) {
                            long j7 = j6 - pg3Var.d;
                            if (j7 >= 0 && j7 <= 262144) {
                                pg3Var.j((int) j7, false);
                            }
                            this.c = null;
                            gl0Var.c();
                            return c(pg3Var, j6, q41Var);
                        }
                        dld.b("Invalid case");
                        return 0;
                    }
                    dl0Var.e = j5;
                    dl0Var.g = j6;
                    dl0Var.h = dl0.a(dl0Var.b, dl0Var.d, j5, dl0Var.f, j6, dl0Var.c);
                } else {
                    dl0Var.d = j5;
                    dl0Var.f = j6;
                    dl0Var.h = dl0.a(dl0Var.b, j5, dl0Var.e, j6, dl0Var.g, dl0Var.c);
                }
            } else {
                this.c = null;
                gl0Var.c();
                return c(pg3Var, j3, q41Var);
            }
        }
    }

    public final void d(long j) {
        dl0 dl0Var = this.c;
        if (dl0Var != null && dl0Var.a == j) {
            return;
        }
        cl0 cl0Var = this.a;
        this.c = new dl0(j, cl0Var.a.c(j), cl0Var.c, cl0Var.d, cl0Var.e, cl0Var.f);
    }
}

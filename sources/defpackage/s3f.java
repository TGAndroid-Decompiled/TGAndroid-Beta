package defpackage;
public abstract class s3f {
    public static int a(kf1 kf1Var, int i, int i2, int i3) {
        boolean z;
        if (Math.max(Math.max(i, i2), i3) <= 31) {
            z = true;
        } else {
            z = false;
        }
        p5f.f(z);
        int i4 = (1 << i) - 1;
        int i5 = (1 << i2) - 1;
        fze.a(fze.a(i4, i5), 1 << i3);
        if (kf1Var.b() >= i) {
            int f = kf1Var.f(i);
            if (f == i4) {
                if (kf1Var.b() >= i2) {
                    int f2 = kf1Var.f(i2);
                    f += f2;
                    if (f2 == i5) {
                        if (kf1Var.b() < i3) {
                            return -1;
                        }
                        return kf1Var.f(i3) + f;
                    }
                } else {
                    return -1;
                }
            }
            return f;
        }
        return -1;
    }

    public static void b(kf1 kf1Var) {
        kf1Var.n(3);
        kf1Var.n(8);
        boolean e = kf1Var.e();
        boolean e2 = kf1Var.e();
        if (e) {
            kf1Var.n(5);
        }
        if (e2) {
            kf1Var.n(6);
        }
    }

    public static void c(kf1 kf1Var) {
        int i;
        int f;
        int f2 = kf1Var.f(2);
        int i2 = 6;
        if (f2 == 0) {
            kf1Var.n(6);
            return;
        }
        int i3 = 5;
        int a = a(kf1Var, 5, 8, 16) + 1;
        if (f2 == 1) {
            kf1Var.n(a * 7);
        } else if (f2 == 2) {
            if (kf1Var.e()) {
                i2 = 8;
                i = 1;
                i3 = 7;
            } else {
                i = 5;
            }
            int i4 = 0;
            while (i4 < a) {
                if (kf1Var.e()) {
                    kf1Var.n(7);
                    f = 0;
                } else {
                    if (kf1Var.f(2) == 3 && kf1Var.f(i3) * i != 0) {
                        kf1Var.m();
                    }
                    f = kf1Var.f(i2) * i;
                    if (f != 0 && f != 180) {
                        kf1Var.m();
                    }
                    kf1Var.m();
                }
                if (f != 0 && f != 180 && kf1Var.e()) {
                    i4++;
                }
                i4++;
            }
        }
    }
}

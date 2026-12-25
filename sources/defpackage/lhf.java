package defpackage;
public abstract class lhf {
    public static int a(bh1 bh1Var, int i, int i2, int i3) {
        boolean z;
        if (Math.max(Math.max(i, i2), i3) <= 31) {
            z = true;
        } else {
            z = false;
        }
        tjf.f(z);
        int i4 = (1 << i) - 1;
        int i5 = (1 << i2) - 1;
        adf.a(adf.a(i4, i5), 1 << i3);
        if (bh1Var.b() >= i) {
            int f = bh1Var.f(i);
            if (f == i4) {
                if (bh1Var.b() >= i2) {
                    int f2 = bh1Var.f(i2);
                    f += f2;
                    if (f2 == i5) {
                        if (bh1Var.b() < i3) {
                            return -1;
                        }
                        return bh1Var.f(i3) + f;
                    }
                } else {
                    return -1;
                }
            }
            return f;
        }
        return -1;
    }

    public static void b(bh1 bh1Var) {
        bh1Var.n(3);
        bh1Var.n(8);
        boolean e = bh1Var.e();
        boolean e2 = bh1Var.e();
        if (e) {
            bh1Var.n(5);
        }
        if (e2) {
            bh1Var.n(6);
        }
    }

    public static void c(bh1 bh1Var) {
        int i;
        int f;
        int f2 = bh1Var.f(2);
        int i2 = 6;
        if (f2 == 0) {
            bh1Var.n(6);
            return;
        }
        int i3 = 5;
        int a = a(bh1Var, 5, 8, 16) + 1;
        if (f2 == 1) {
            bh1Var.n(a * 7);
        } else if (f2 == 2) {
            if (bh1Var.e()) {
                i2 = 8;
                i = 1;
                i3 = 7;
            } else {
                i = 5;
            }
            int i4 = 0;
            while (i4 < a) {
                if (bh1Var.e()) {
                    bh1Var.n(7);
                    f = 0;
                } else {
                    if (bh1Var.f(2) == 3 && bh1Var.f(i3) * i != 0) {
                        bh1Var.m();
                    }
                    f = bh1Var.f(i2) * i;
                    if (f != 0 && f != 180) {
                        bh1Var.m();
                    }
                    bh1Var.m();
                }
                if (f != 0 && f != 180 && bh1Var.e()) {
                    i4++;
                }
                i4++;
            }
        }
    }
}

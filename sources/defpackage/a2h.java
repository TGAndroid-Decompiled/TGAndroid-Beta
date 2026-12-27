package defpackage;
public abstract class a2h {
    public static int a(xg1 xg1Var, int i, int i2, int i3) {
        boolean z;
        if (Math.max(Math.max(i, i2), i3) <= 31) {
            z = true;
        } else {
            z = false;
        }
        i4h.f(z);
        int i4 = (1 << i) - 1;
        int i5 = (1 << i2) - 1;
        pxg.a(pxg.a(i4, i5), 1 << i3);
        if (xg1Var.b() >= i) {
            int f = xg1Var.f(i);
            if (f == i4) {
                if (xg1Var.b() >= i2) {
                    int f2 = xg1Var.f(i2);
                    f += f2;
                    if (f2 == i5) {
                        if (xg1Var.b() < i3) {
                            return -1;
                        }
                        return xg1Var.f(i3) + f;
                    }
                } else {
                    return -1;
                }
            }
            return f;
        }
        return -1;
    }

    public static void b(xg1 xg1Var) {
        xg1Var.n(3);
        xg1Var.n(8);
        boolean e = xg1Var.e();
        boolean e2 = xg1Var.e();
        if (e) {
            xg1Var.n(5);
        }
        if (e2) {
            xg1Var.n(6);
        }
    }

    public static void c(xg1 xg1Var) {
        int i;
        int f;
        int f2 = xg1Var.f(2);
        int i2 = 6;
        if (f2 == 0) {
            xg1Var.n(6);
            return;
        }
        int i3 = 5;
        int a = a(xg1Var, 5, 8, 16) + 1;
        if (f2 == 1) {
            xg1Var.n(a * 7);
        } else if (f2 == 2) {
            if (xg1Var.e()) {
                i2 = 8;
                i = 1;
                i3 = 7;
            } else {
                i = 5;
            }
            int i4 = 0;
            while (i4 < a) {
                if (xg1Var.e()) {
                    xg1Var.n(7);
                    f = 0;
                } else {
                    if (xg1Var.f(2) == 3 && xg1Var.f(i3) * i != 0) {
                        xg1Var.m();
                    }
                    f = xg1Var.f(i2) * i;
                    if (f != 0 && f != 180) {
                        xg1Var.m();
                    }
                    xg1Var.m();
                }
                if (f != 0 && f != 180 && xg1Var.e()) {
                    i4++;
                }
                i4++;
            }
        }
    }
}

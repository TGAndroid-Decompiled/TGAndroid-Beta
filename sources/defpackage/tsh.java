package defpackage;
public abstract class tsh {
    public static int a(of1 of1Var, int i, int i2, int i3) {
        boolean z;
        if (Math.max(Math.max(i, i2), i3) <= 31) {
            z = true;
        } else {
            z = false;
        }
        evh.f(z);
        int i4 = (1 << i) - 1;
        int i5 = (1 << i2) - 1;
        ooh.a(ooh.a(i4, i5), 1 << i3);
        if (of1Var.b() >= i) {
            int f = of1Var.f(i);
            if (f == i4) {
                if (of1Var.b() >= i2) {
                    int f2 = of1Var.f(i2);
                    f += f2;
                    if (f2 == i5) {
                        if (of1Var.b() < i3) {
                            return -1;
                        }
                        return of1Var.f(i3) + f;
                    }
                } else {
                    return -1;
                }
            }
            return f;
        }
        return -1;
    }

    public static void b(of1 of1Var) {
        of1Var.n(3);
        of1Var.n(8);
        boolean e = of1Var.e();
        boolean e2 = of1Var.e();
        if (e) {
            of1Var.n(5);
        }
        if (e2) {
            of1Var.n(6);
        }
    }

    public static void c(of1 of1Var) {
        int i;
        int f;
        int f2 = of1Var.f(2);
        int i2 = 6;
        if (f2 == 0) {
            of1Var.n(6);
            return;
        }
        int i3 = 5;
        int a = a(of1Var, 5, 8, 16) + 1;
        if (f2 == 1) {
            of1Var.n(a * 7);
        } else if (f2 == 2) {
            if (of1Var.e()) {
                i2 = 8;
                i = 1;
                i3 = 7;
            } else {
                i = 5;
            }
            int i4 = 0;
            while (i4 < a) {
                if (of1Var.e()) {
                    of1Var.n(7);
                    f = 0;
                } else {
                    if (of1Var.f(2) == 3 && of1Var.f(i3) * i != 0) {
                        of1Var.m();
                    }
                    f = of1Var.f(i2) * i;
                    if (f != 0 && f != 180) {
                        of1Var.m();
                    }
                    of1Var.m();
                }
                if (f != 0 && f != 180 && of1Var.e()) {
                    i4++;
                }
                i4++;
            }
        }
    }
}

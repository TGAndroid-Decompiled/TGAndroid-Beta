package defpackage;
public abstract class b0f {
    public static int a(ne1 ne1Var, int i, int i2, int i3) {
        boolean z;
        if (Math.max(Math.max(i, i2), i3) <= 31) {
            z = true;
        } else {
            z = false;
        }
        x1f.f(z);
        int i4 = (1 << i) - 1;
        int i5 = (1 << i2) - 1;
        rve.a(rve.a(i4, i5), 1 << i3);
        if (ne1Var.b() >= i) {
            int f = ne1Var.f(i);
            if (f == i4) {
                if (ne1Var.b() >= i2) {
                    int f2 = ne1Var.f(i2);
                    f += f2;
                    if (f2 == i5) {
                        if (ne1Var.b() < i3) {
                            return -1;
                        }
                        return ne1Var.f(i3) + f;
                    }
                } else {
                    return -1;
                }
            }
            return f;
        }
        return -1;
    }

    public static void b(ne1 ne1Var) {
        ne1Var.n(3);
        ne1Var.n(8);
        boolean e = ne1Var.e();
        boolean e2 = ne1Var.e();
        if (e) {
            ne1Var.n(5);
        }
        if (e2) {
            ne1Var.n(6);
        }
    }

    public static void c(ne1 ne1Var) {
        int i;
        int f;
        int f2 = ne1Var.f(2);
        int i2 = 6;
        if (f2 == 0) {
            ne1Var.n(6);
            return;
        }
        int i3 = 5;
        int a = a(ne1Var, 5, 8, 16) + 1;
        if (f2 == 1) {
            ne1Var.n(a * 7);
        } else if (f2 == 2) {
            if (ne1Var.e()) {
                i2 = 8;
                i = 1;
                i3 = 7;
            } else {
                i = 5;
            }
            int i4 = 0;
            while (i4 < a) {
                if (ne1Var.e()) {
                    ne1Var.n(7);
                    f = 0;
                } else {
                    if (ne1Var.f(2) == 3 && ne1Var.f(i3) * i != 0) {
                        ne1Var.m();
                    }
                    f = ne1Var.f(i2) * i;
                    if (f != 0 && f != 180) {
                        ne1Var.m();
                    }
                    ne1Var.m();
                }
                if (f != 0 && f != 180 && ne1Var.e()) {
                    i4++;
                }
                i4++;
            }
        }
    }
}

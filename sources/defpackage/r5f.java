package defpackage;
public abstract class r5f {
    public static int a(nf1 nf1Var, int i, int i2, int i3) {
        boolean z;
        if (Math.max(Math.max(i, i2), i3) <= 31) {
            z = true;
        } else {
            z = false;
        }
        o7f.f(z);
        int i4 = (1 << i) - 1;
        int i5 = (1 << i2) - 1;
        g1f.a(g1f.a(i4, i5), 1 << i3);
        if (nf1Var.b() >= i) {
            int f = nf1Var.f(i);
            if (f == i4) {
                if (nf1Var.b() >= i2) {
                    int f2 = nf1Var.f(i2);
                    f += f2;
                    if (f2 == i5) {
                        if (nf1Var.b() < i3) {
                            return -1;
                        }
                        return nf1Var.f(i3) + f;
                    }
                } else {
                    return -1;
                }
            }
            return f;
        }
        return -1;
    }

    public static void b(nf1 nf1Var) {
        nf1Var.n(3);
        nf1Var.n(8);
        boolean e = nf1Var.e();
        boolean e2 = nf1Var.e();
        if (e) {
            nf1Var.n(5);
        }
        if (e2) {
            nf1Var.n(6);
        }
    }

    public static void c(nf1 nf1Var) {
        int i;
        int f;
        int f2 = nf1Var.f(2);
        int i2 = 6;
        if (f2 == 0) {
            nf1Var.n(6);
            return;
        }
        int i3 = 5;
        int a = a(nf1Var, 5, 8, 16) + 1;
        if (f2 == 1) {
            nf1Var.n(a * 7);
        } else if (f2 == 2) {
            if (nf1Var.e()) {
                i2 = 8;
                i = 1;
                i3 = 7;
            } else {
                i = 5;
            }
            int i4 = 0;
            while (i4 < a) {
                if (nf1Var.e()) {
                    nf1Var.n(7);
                    f = 0;
                } else {
                    if (nf1Var.f(2) == 3 && nf1Var.f(i3) * i != 0) {
                        nf1Var.m();
                    }
                    f = nf1Var.f(i2) * i;
                    if (f != 0 && f != 180) {
                        nf1Var.m();
                    }
                    nf1Var.m();
                }
                if (f != 0 && f != 180 && nf1Var.e()) {
                    i4++;
                }
                i4++;
            }
        }
    }
}

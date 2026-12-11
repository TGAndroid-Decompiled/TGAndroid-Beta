package defpackage;
public abstract class j3f {
    public static int a(jf1 jf1Var, int i, int i2, int i3) {
        boolean z;
        if (Math.max(Math.max(i, i2), i3) <= 31) {
            z = true;
        } else {
            z = false;
        }
        g5f.f(z);
        int i4 = (1 << i) - 1;
        int i5 = (1 << i2) - 1;
        wye.a(wye.a(i4, i5), 1 << i3);
        if (jf1Var.b() >= i) {
            int f = jf1Var.f(i);
            if (f == i4) {
                if (jf1Var.b() >= i2) {
                    int f2 = jf1Var.f(i2);
                    f += f2;
                    if (f2 == i5) {
                        if (jf1Var.b() < i3) {
                            return -1;
                        }
                        return jf1Var.f(i3) + f;
                    }
                } else {
                    return -1;
                }
            }
            return f;
        }
        return -1;
    }

    public static void b(jf1 jf1Var) {
        jf1Var.n(3);
        jf1Var.n(8);
        boolean e = jf1Var.e();
        boolean e2 = jf1Var.e();
        if (e) {
            jf1Var.n(5);
        }
        if (e2) {
            jf1Var.n(6);
        }
    }

    public static void c(jf1 jf1Var) {
        int i;
        int f;
        int f2 = jf1Var.f(2);
        int i2 = 6;
        if (f2 == 0) {
            jf1Var.n(6);
            return;
        }
        int i3 = 5;
        int a = a(jf1Var, 5, 8, 16) + 1;
        if (f2 == 1) {
            jf1Var.n(a * 7);
        } else if (f2 == 2) {
            if (jf1Var.e()) {
                i2 = 8;
                i = 1;
                i3 = 7;
            } else {
                i = 5;
            }
            int i4 = 0;
            while (i4 < a) {
                if (jf1Var.e()) {
                    jf1Var.n(7);
                    f = 0;
                } else {
                    if (jf1Var.f(2) == 3 && jf1Var.f(i3) * i != 0) {
                        jf1Var.m();
                    }
                    f = jf1Var.f(i2) * i;
                    if (f != 0 && f != 180) {
                        jf1Var.m();
                    }
                    jf1Var.m();
                }
                if (f != 0 && f != 180 && jf1Var.e()) {
                    i4++;
                }
                i4++;
            }
        }
    }
}

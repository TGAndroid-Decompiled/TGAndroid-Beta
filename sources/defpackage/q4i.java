package defpackage;
public abstract class q4i {
    public static int a(af1 af1Var, int i, int i2, int i3) {
        boolean z;
        long j;
        if (Math.max(Math.max(i, i2), i3) <= 31) {
            z = true;
        } else {
            z = false;
        }
        a7i.f(z);
        int i4 = (1 << i) - 1;
        int i5 = (1 << i2) - 1;
        long j2 = i4 + i5;
        long j3 = (int) j2;
        if (j2 == j3) {
            if (j3 + (1 << i3) == ((int) j)) {
                if (af1Var.b() >= i) {
                    int f = af1Var.f(i);
                    if (f == i4) {
                        if (af1Var.b() >= i2) {
                            int f2 = af1Var.f(i2);
                            f += f2;
                            if (f2 == i5) {
                                if (af1Var.b() < i3) {
                                    return -1;
                                }
                                return af1Var.f(i3) + f;
                            }
                        } else {
                            return -1;
                        }
                    }
                    return f;
                }
                return -1;
            }
            throw new ArithmeticException();
        }
        throw new ArithmeticException();
    }

    public static void b(af1 af1Var) {
        af1Var.n(3);
        af1Var.n(8);
        boolean e = af1Var.e();
        boolean e2 = af1Var.e();
        if (e) {
            af1Var.n(5);
        }
        if (e2) {
            af1Var.n(6);
        }
    }

    public static void c(af1 af1Var) {
        int i;
        int f;
        int f2 = af1Var.f(2);
        int i2 = 6;
        if (f2 == 0) {
            af1Var.n(6);
            return;
        }
        int i3 = 5;
        int a = a(af1Var, 5, 8, 16) + 1;
        if (f2 == 1) {
            af1Var.n(a * 7);
        } else if (f2 == 2) {
            if (af1Var.e()) {
                i2 = 8;
                i = 1;
                i3 = 7;
            } else {
                i = 5;
            }
            int i4 = 0;
            while (i4 < a) {
                if (af1Var.e()) {
                    af1Var.n(7);
                    f = 0;
                } else {
                    if (af1Var.f(2) == 3 && af1Var.f(i3) * i != 0) {
                        af1Var.m();
                    }
                    f = af1Var.f(i2) * i;
                    if (f != 0 && f != 180) {
                        af1Var.m();
                    }
                    af1Var.m();
                }
                if (f != 0 && f != 180 && af1Var.e()) {
                    i4++;
                }
                i4++;
            }
        }
    }
}

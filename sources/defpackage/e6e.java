package defpackage;
public abstract class e6e {
    public static void a(long j, p68 p68Var, wbc[] wbcVarArr) {
        int i;
        int i2;
        boolean z;
        while (true) {
            boolean z2 = true;
            if (p68Var.a() > 1) {
                int i3 = 0;
                while (true) {
                    if (p68Var.a() == 0) {
                        i = -1;
                        break;
                    }
                    int A = p68Var.A();
                    i3 += A;
                    if (A != 255) {
                        i = i3;
                        break;
                    }
                }
                int i4 = 0;
                while (true) {
                    if (p68Var.a() == 0) {
                        i4 = -1;
                        break;
                    }
                    int A2 = p68Var.A();
                    i4 += A2;
                    if (A2 != 255) {
                        break;
                    }
                }
                int i5 = p68Var.b + i4;
                if (i4 != -1 && i4 <= p68Var.a()) {
                    if (i == 4 && i4 >= 8) {
                        int A3 = p68Var.A();
                        int H = p68Var.H();
                        if (H == 49) {
                            i2 = p68Var.m();
                        } else {
                            i2 = 0;
                        }
                        int A4 = p68Var.A();
                        if (H == 47) {
                            p68Var.O(1);
                        }
                        if (A3 == 181 && ((H == 49 || H == 47) && A4 == 3)) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (H == 49) {
                            if (i2 != 1195456820) {
                                z2 = false;
                            }
                            z &= z2;
                        }
                        if (z) {
                            b(j, p68Var, wbcVarArr);
                        }
                    }
                } else {
                    zpd.f("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                    i5 = p68Var.c;
                }
                p68Var.N(i5);
            } else {
                return;
            }
        }
    }

    public static void b(long j, p68 p68Var, wbc[] wbcVarArr) {
        boolean z;
        int A = p68Var.A();
        if ((A & 64) != 0) {
            p68Var.O(1);
            int i = (A & 31) * 3;
            int i2 = p68Var.b;
            for (wbc wbcVar : wbcVarArr) {
                p68Var.N(i2);
                wbcVar.e(i, p68Var);
                if (j != -9223372036854775807L) {
                    z = true;
                } else {
                    z = false;
                }
                a7f.p(z);
                wbcVar.a(j, 1, i, 0, null);
            }
        }
    }
}

package defpackage;
public abstract class o6e {
    public static void a(long j, s68 s68Var, dcc[] dccVarArr) {
        int i;
        int i2;
        boolean z;
        while (true) {
            boolean z2 = true;
            if (s68Var.a() > 1) {
                int i3 = 0;
                while (true) {
                    if (s68Var.a() == 0) {
                        i = -1;
                        break;
                    }
                    int A = s68Var.A();
                    i3 += A;
                    if (A != 255) {
                        i = i3;
                        break;
                    }
                }
                int i4 = 0;
                while (true) {
                    if (s68Var.a() == 0) {
                        i4 = -1;
                        break;
                    }
                    int A2 = s68Var.A();
                    i4 += A2;
                    if (A2 != 255) {
                        break;
                    }
                }
                int i5 = s68Var.b + i4;
                if (i4 != -1 && i4 <= s68Var.a()) {
                    if (i == 4 && i4 >= 8) {
                        int A3 = s68Var.A();
                        int H = s68Var.H();
                        if (H == 49) {
                            i2 = s68Var.m();
                        } else {
                            i2 = 0;
                        }
                        int A4 = s68Var.A();
                        if (H == 47) {
                            s68Var.O(1);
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
                            b(j, s68Var, dccVarArr);
                        }
                    }
                } else {
                    jqd.f("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                    i5 = s68Var.c;
                }
                s68Var.N(i5);
            } else {
                return;
            }
        }
    }

    public static void b(long j, s68 s68Var, dcc[] dccVarArr) {
        boolean z;
        int A = s68Var.A();
        if ((A & 64) != 0) {
            s68Var.O(1);
            int i = (A & 31) * 3;
            int i2 = s68Var.b;
            for (dcc dccVar : dccVarArr) {
                s68Var.N(i2);
                dccVar.e(i, s68Var);
                if (j != -9223372036854775807L) {
                    z = true;
                } else {
                    z = false;
                }
                k7f.p(z);
                dccVar.a(j, 1, i, 0, null);
            }
        }
    }
}

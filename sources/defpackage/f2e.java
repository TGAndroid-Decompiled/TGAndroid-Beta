package defpackage;
public abstract class f2e {
    public static void a(long j, c38 c38Var, u7c[] u7cVarArr) {
        int i;
        int i2;
        boolean z;
        while (true) {
            boolean z2 = true;
            if (c38Var.a() > 1) {
                int i3 = 0;
                while (true) {
                    if (c38Var.a() == 0) {
                        i = -1;
                        break;
                    }
                    int A = c38Var.A();
                    i3 += A;
                    if (A != 255) {
                        i = i3;
                        break;
                    }
                }
                int i4 = 0;
                while (true) {
                    if (c38Var.a() == 0) {
                        i4 = -1;
                        break;
                    }
                    int A2 = c38Var.A();
                    i4 += A2;
                    if (A2 != 255) {
                        break;
                    }
                }
                int i5 = c38Var.b + i4;
                if (i4 != -1 && i4 <= c38Var.a()) {
                    if (i == 4 && i4 >= 8) {
                        int A3 = c38Var.A();
                        int H = c38Var.H();
                        if (H == 49) {
                            i2 = c38Var.m();
                        } else {
                            i2 = 0;
                        }
                        int A4 = c38Var.A();
                        if (H == 47) {
                            c38Var.O(1);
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
                            b(j, c38Var, u7cVarArr);
                        }
                    }
                } else {
                    amd.f("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                    i5 = c38Var.c;
                }
                c38Var.N(i5);
            } else {
                return;
            }
        }
    }

    public static void b(long j, c38 c38Var, u7c[] u7cVarArr) {
        boolean z;
        int A = c38Var.A();
        if ((A & 64) != 0) {
            c38Var.O(1);
            int i = (A & 31) * 3;
            int i2 = c38Var.b;
            for (u7c u7cVar : u7cVarArr) {
                c38Var.N(i2);
                u7cVar.e(i, c38Var);
                if (j != -9223372036854775807L) {
                    z = true;
                } else {
                    z = false;
                }
                v2f.p(z);
                u7cVar.a(j, 1, i, 0, null);
            }
        }
    }
}

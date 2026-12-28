package defpackage;
public abstract class lug {
    public static void a(long j, z68 z68Var, axe[] axeVarArr) {
        int i;
        int i2;
        boolean z;
        while (true) {
            boolean z2 = true;
            if (z68Var.a() > 1) {
                int i3 = 0;
                while (true) {
                    if (z68Var.a() == 0) {
                        i = -1;
                        break;
                    }
                    int A = z68Var.A();
                    i3 += A;
                    if (A != 255) {
                        i = i3;
                        break;
                    }
                }
                int i4 = 0;
                while (true) {
                    if (z68Var.a() == 0) {
                        i4 = -1;
                        break;
                    }
                    int A2 = z68Var.A();
                    i4 += A2;
                    if (A2 != 255) {
                        break;
                    }
                }
                int i5 = z68Var.b + i4;
                if (i4 != -1 && i4 <= z68Var.a()) {
                    if (i == 4 && i4 >= 8) {
                        int A3 = z68Var.A();
                        int H = z68Var.H();
                        if (H == 49) {
                            i2 = z68Var.m();
                        } else {
                            i2 = 0;
                        }
                        int A4 = z68Var.A();
                        if (H == 47) {
                            z68Var.O(1);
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
                            b(j, z68Var, axeVarArr);
                        }
                    }
                } else {
                    cdg.g("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                    i5 = z68Var.c;
                }
                z68Var.N(i5);
            } else {
                return;
            }
        }
    }

    public static void b(long j, z68 z68Var, axe[] axeVarArr) {
        boolean z;
        int A = z68Var.A();
        if ((A & 64) != 0) {
            z68Var.O(1);
            int i = (A & 31) * 3;
            int i2 = z68Var.b;
            for (axe axeVar : axeVarArr) {
                z68Var.N(i2);
                axeVar.e(i, z68Var);
                if (j != -9223372036854775807L) {
                    z = true;
                } else {
                    z = false;
                }
                evh.q(z);
                axeVar.a(j, 1, i, 0, null);
            }
        }
    }
}

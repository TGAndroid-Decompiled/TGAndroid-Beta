package defpackage;
public abstract class t4e {
    public static void a(long j, z58 z58Var, jac[] jacVarArr) {
        int i;
        int i2;
        boolean z;
        while (true) {
            boolean z2 = true;
            if (z58Var.a() > 1) {
                int i3 = 0;
                while (true) {
                    if (z58Var.a() == 0) {
                        i = -1;
                        break;
                    }
                    int A = z58Var.A();
                    i3 += A;
                    if (A != 255) {
                        i = i3;
                        break;
                    }
                }
                int i4 = 0;
                while (true) {
                    if (z58Var.a() == 0) {
                        i4 = -1;
                        break;
                    }
                    int A2 = z58Var.A();
                    i4 += A2;
                    if (A2 != 255) {
                        break;
                    }
                }
                int i5 = z58Var.b + i4;
                if (i4 != -1 && i4 <= z58Var.a()) {
                    if (i == 4 && i4 >= 8) {
                        int A3 = z58Var.A();
                        int H = z58Var.H();
                        if (H == 49) {
                            i2 = z58Var.m();
                        } else {
                            i2 = 0;
                        }
                        int A4 = z58Var.A();
                        if (H == 47) {
                            z58Var.O(1);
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
                            b(j, z58Var, jacVarArr);
                        }
                    }
                } else {
                    ood.f("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                    i5 = z58Var.c;
                }
                z58Var.N(i5);
            } else {
                return;
            }
        }
    }

    public static void b(long j, z58 z58Var, jac[] jacVarArr) {
        boolean z;
        int A = z58Var.A();
        if ((A & 64) != 0) {
            z58Var.O(1);
            int i = (A & 31) * 3;
            int i2 = z58Var.b;
            for (jac jacVar : jacVarArr) {
                z58Var.N(i2);
                jacVar.e(i, z58Var);
                if (j != -9223372036854775807L) {
                    z = true;
                } else {
                    z = false;
                }
                p5f.p(z);
                jacVar.a(j, 1, i, 0, null);
            }
        }
    }
}

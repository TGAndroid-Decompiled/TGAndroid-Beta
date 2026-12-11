package defpackage;
public abstract class m4e {
    public static void a(long j, o58 o58Var, dac[] dacVarArr) {
        int i;
        int i2;
        boolean z;
        while (true) {
            boolean z2 = true;
            if (o58Var.a() > 1) {
                int i3 = 0;
                while (true) {
                    if (o58Var.a() == 0) {
                        i = -1;
                        break;
                    }
                    int A = o58Var.A();
                    i3 += A;
                    if (A != 255) {
                        i = i3;
                        break;
                    }
                }
                int i4 = 0;
                while (true) {
                    if (o58Var.a() == 0) {
                        i4 = -1;
                        break;
                    }
                    int A2 = o58Var.A();
                    i4 += A2;
                    if (A2 != 255) {
                        break;
                    }
                }
                int i5 = o58Var.b + i4;
                if (i4 != -1 && i4 <= o58Var.a()) {
                    if (i == 4 && i4 >= 8) {
                        int A3 = o58Var.A();
                        int H = o58Var.H();
                        if (H == 49) {
                            i2 = o58Var.m();
                        } else {
                            i2 = 0;
                        }
                        int A4 = o58Var.A();
                        if (H == 47) {
                            o58Var.O(1);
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
                            b(j, o58Var, dacVarArr);
                        }
                    }
                } else {
                    hod.f("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                    i5 = o58Var.c;
                }
                o58Var.N(i5);
            } else {
                return;
            }
        }
    }

    public static void b(long j, o58 o58Var, dac[] dacVarArr) {
        boolean z;
        int A = o58Var.A();
        if ((A & 64) != 0) {
            o58Var.O(1);
            int i = (A & 31) * 3;
            int i2 = o58Var.b;
            for (dac dacVar : dacVarArr) {
                o58Var.N(i2);
                dacVar.e(i, o58Var);
                if (j != -9223372036854775807L) {
                    z = true;
                } else {
                    z = false;
                }
                g5f.p(z);
                dacVar.a(j, 1, i, 0, null);
            }
        }
    }
}

package defpackage;
public abstract class m3g {
    public static void a(long j, te8 te8Var, z5e[] z5eVarArr) {
        int i;
        int i2;
        boolean z;
        while (true) {
            boolean z2 = true;
            if (te8Var.a() > 1) {
                int i3 = 0;
                while (true) {
                    if (te8Var.a() == 0) {
                        i = -1;
                        break;
                    }
                    int A = te8Var.A();
                    i3 += A;
                    if (A != 255) {
                        i = i3;
                        break;
                    }
                }
                int i4 = 0;
                while (true) {
                    if (te8Var.a() == 0) {
                        i4 = -1;
                        break;
                    }
                    int A2 = te8Var.A();
                    i4 += A2;
                    if (A2 != 255) {
                        break;
                    }
                }
                int i5 = te8Var.b + i4;
                if (i4 != -1 && i4 <= te8Var.a()) {
                    if (i == 4 && i4 >= 8) {
                        int A3 = te8Var.A();
                        int H = te8Var.H();
                        if (H == 49) {
                            i2 = te8Var.m();
                        } else {
                            i2 = 0;
                        }
                        int A4 = te8Var.A();
                        if (H == 47) {
                            te8Var.O(1);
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
                            b(j, te8Var, z5eVarArr);
                        }
                    }
                } else {
                    rmf.g("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                    i5 = te8Var.c;
                }
                te8Var.N(i5);
            } else {
                return;
            }
        }
    }

    public static void b(long j, te8 te8Var, z5e[] z5eVarArr) {
        boolean z;
        int A = te8Var.A();
        if ((A & 64) != 0) {
            te8Var.O(1);
            int i = (A & 31) * 3;
            int i2 = te8Var.b;
            for (z5e z5eVar : z5eVarArr) {
                te8Var.N(i2);
                z5eVar.e(i, te8Var);
                if (j != -9223372036854775807L) {
                    z = true;
                } else {
                    z = false;
                }
                i4h.q(z);
                z5eVar.a(j, 1, i, 0, null);
            }
        }
    }
}

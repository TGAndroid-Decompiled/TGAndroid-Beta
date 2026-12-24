package defpackage;
public abstract class ake {
    public static void a(long j, ye8 ye8Var, vmc[] vmcVarArr) {
        int i;
        int i2;
        boolean z;
        while (true) {
            boolean z2 = true;
            if (ye8Var.a() > 1) {
                int i3 = 0;
                while (true) {
                    if (ye8Var.a() == 0) {
                        i = -1;
                        break;
                    }
                    int A = ye8Var.A();
                    i3 += A;
                    if (A != 255) {
                        i = i3;
                        break;
                    }
                }
                int i4 = 0;
                while (true) {
                    if (ye8Var.a() == 0) {
                        i4 = -1;
                        break;
                    }
                    int A2 = ye8Var.A();
                    i4 += A2;
                    if (A2 != 255) {
                        break;
                    }
                }
                int i5 = ye8Var.b + i4;
                if (i4 != -1 && i4 <= ye8Var.a()) {
                    if (i == 4 && i4 >= 8) {
                        int A3 = ye8Var.A();
                        int H = ye8Var.H();
                        if (H == 49) {
                            i2 = ye8Var.m();
                        } else {
                            i2 = 0;
                        }
                        int A4 = ye8Var.A();
                        if (H == 47) {
                            ye8Var.O(1);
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
                            b(j, ye8Var, vmcVarArr);
                        }
                    }
                } else {
                    j3e.g("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                    i5 = ye8Var.c;
                }
                ye8Var.N(i5);
            } else {
                return;
            }
        }
    }

    public static void b(long j, ye8 ye8Var, vmc[] vmcVarArr) {
        boolean z;
        int A = ye8Var.A();
        if ((A & 64) != 0) {
            ye8Var.O(1);
            int i = (A & 31) * 3;
            int i2 = ye8Var.b;
            for (vmc vmcVar : vmcVarArr) {
                ye8Var.N(i2);
                vmcVar.e(i, ye8Var);
                if (j != -9223372036854775807L) {
                    z = true;
                } else {
                    z = false;
                }
                alf.q(z);
                vmcVar.a(j, 1, i, 0, null);
            }
        }
    }
}

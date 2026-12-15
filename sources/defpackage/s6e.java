package defpackage;
public abstract class s6e {
    public static void a(long j, v68 v68Var, hcc[] hccVarArr) {
        int i;
        int i2;
        boolean z;
        while (true) {
            boolean z2 = true;
            if (v68Var.a() > 1) {
                int i3 = 0;
                while (true) {
                    if (v68Var.a() == 0) {
                        i = -1;
                        break;
                    }
                    int A = v68Var.A();
                    i3 += A;
                    if (A != 255) {
                        i = i3;
                        break;
                    }
                }
                int i4 = 0;
                while (true) {
                    if (v68Var.a() == 0) {
                        i4 = -1;
                        break;
                    }
                    int A2 = v68Var.A();
                    i4 += A2;
                    if (A2 != 255) {
                        break;
                    }
                }
                int i5 = v68Var.b + i4;
                if (i4 != -1 && i4 <= v68Var.a()) {
                    if (i == 4 && i4 >= 8) {
                        int A3 = v68Var.A();
                        int H = v68Var.H();
                        if (H == 49) {
                            i2 = v68Var.m();
                        } else {
                            i2 = 0;
                        }
                        int A4 = v68Var.A();
                        if (H == 47) {
                            v68Var.O(1);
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
                            b(j, v68Var, hccVarArr);
                        }
                    }
                } else {
                    nqd.f("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                    i5 = v68Var.c;
                }
                v68Var.N(i5);
            } else {
                return;
            }
        }
    }

    public static void b(long j, v68 v68Var, hcc[] hccVarArr) {
        boolean z;
        int A = v68Var.A();
        if ((A & 64) != 0) {
            v68Var.O(1);
            int i = (A & 31) * 3;
            int i2 = v68Var.b;
            for (hcc hccVar : hccVarArr) {
                v68Var.N(i2);
                hccVar.e(i, v68Var);
                if (j != -9223372036854775807L) {
                    z = true;
                } else {
                    z = false;
                }
                o7f.p(z);
                hccVar.a(j, 1, i, 0, null);
            }
        }
    }
}

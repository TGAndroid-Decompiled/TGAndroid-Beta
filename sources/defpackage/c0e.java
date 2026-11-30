package defpackage;
public abstract class c0e {
    public static void a(long j, i18 i18Var, v5c[] v5cVarArr) {
        int i;
        int i2;
        boolean z;
        while (true) {
            boolean z2 = true;
            if (i18Var.a() > 1) {
                int i3 = 0;
                while (true) {
                    if (i18Var.a() == 0) {
                        i = -1;
                        break;
                    }
                    int A = i18Var.A();
                    i3 += A;
                    if (A != 255) {
                        i = i3;
                        break;
                    }
                }
                int i4 = 0;
                while (true) {
                    if (i18Var.a() == 0) {
                        i4 = -1;
                        break;
                    }
                    int A2 = i18Var.A();
                    i4 += A2;
                    if (A2 != 255) {
                        break;
                    }
                }
                int i5 = i18Var.b + i4;
                if (i4 != -1 && i4 <= i18Var.a()) {
                    if (i == 4 && i4 >= 8) {
                        int A3 = i18Var.A();
                        int H = i18Var.H();
                        if (H == 49) {
                            i2 = i18Var.m();
                        } else {
                            i2 = 0;
                        }
                        int A4 = i18Var.A();
                        if (H == 47) {
                            i18Var.O(1);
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
                            b(j, i18Var, v5cVarArr);
                        }
                    }
                } else {
                    xjd.f("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                    i5 = i18Var.c;
                }
                i18Var.N(i5);
            } else {
                return;
            }
        }
    }

    public static void b(long j, i18 i18Var, v5c[] v5cVarArr) {
        boolean z;
        int A = i18Var.A();
        if ((A & 64) != 0) {
            i18Var.O(1);
            int i = (A & 31) * 3;
            int i2 = i18Var.b;
            for (v5c v5cVar : v5cVarArr) {
                i18Var.N(i2);
                v5cVar.e(i, i18Var);
                if (j != -9223372036854775807L) {
                    z = true;
                } else {
                    z = false;
                }
                u0f.p(z);
                v5cVar.a(j, 1, i, 0, null);
            }
        }
    }
}

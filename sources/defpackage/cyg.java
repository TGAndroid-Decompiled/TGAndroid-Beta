package defpackage;
public abstract class cyg {
    public static void a(long j, r88 r88Var, e0f[] e0fVarArr) {
        int i;
        int i2;
        boolean z;
        while (true) {
            boolean z2 = true;
            if (r88Var.a() > 1) {
                int i3 = 0;
                while (true) {
                    if (r88Var.a() == 0) {
                        i = -1;
                        break;
                    }
                    int A = r88Var.A();
                    i3 += A;
                    if (A != 255) {
                        i = i3;
                        break;
                    }
                }
                int i4 = 0;
                while (true) {
                    if (r88Var.a() == 0) {
                        i4 = -1;
                        break;
                    }
                    int A2 = r88Var.A();
                    i4 += A2;
                    if (A2 != 255) {
                        break;
                    }
                }
                int i5 = r88Var.b + i4;
                if (i4 != -1 && i4 <= r88Var.a()) {
                    if (i == 4 && i4 >= 8) {
                        int A3 = r88Var.A();
                        int H = r88Var.H();
                        if (H == 49) {
                            i2 = r88Var.m();
                        } else {
                            i2 = 0;
                        }
                        int A4 = r88Var.A();
                        if (H == 47) {
                            r88Var.O(1);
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
                            b(j, r88Var, e0fVarArr);
                        }
                    }
                } else {
                    tgg.g("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                    i5 = r88Var.c;
                }
                r88Var.N(i5);
            } else {
                return;
            }
        }
    }

    public static void b(long j, r88 r88Var, e0f[] e0fVarArr) {
        boolean z;
        int A = r88Var.A();
        if ((A & 64) != 0) {
            r88Var.O(1);
            int i = (A & 31) * 3;
            int i2 = r88Var.b;
            for (e0f e0fVar : e0fVarArr) {
                r88Var.N(i2);
                e0fVar.e(i, r88Var);
                if (j != -9223372036854775807L) {
                    z = true;
                } else {
                    z = false;
                }
                wyh.q(z);
                e0fVar.a(j, 1, i, 0, null);
            }
        }
    }
}

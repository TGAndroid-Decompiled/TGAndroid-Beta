package defpackage;
public abstract class a4e {
    public static void a(long j, r48 r48Var, p9c[] p9cVarArr) {
        int i;
        int i2;
        boolean z;
        while (true) {
            boolean z2 = true;
            if (r48Var.a() > 1) {
                int i3 = 0;
                while (true) {
                    if (r48Var.a() == 0) {
                        i = -1;
                        break;
                    }
                    int A = r48Var.A();
                    i3 += A;
                    if (A != 255) {
                        i = i3;
                        break;
                    }
                }
                int i4 = 0;
                while (true) {
                    if (r48Var.a() == 0) {
                        i4 = -1;
                        break;
                    }
                    int A2 = r48Var.A();
                    i4 += A2;
                    if (A2 != 255) {
                        break;
                    }
                }
                int i5 = r48Var.b + i4;
                if (i4 != -1 && i4 <= r48Var.a()) {
                    if (i == 4 && i4 >= 8) {
                        int A3 = r48Var.A();
                        int H = r48Var.H();
                        if (H == 49) {
                            i2 = r48Var.m();
                        } else {
                            i2 = 0;
                        }
                        int A4 = r48Var.A();
                        if (H == 47) {
                            r48Var.O(1);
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
                            b(j, r48Var, p9cVarArr);
                        }
                    }
                } else {
                    vnd.f("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                    i5 = r48Var.c;
                }
                r48Var.N(i5);
            } else {
                return;
            }
        }
    }

    public static void b(long j, r48 r48Var, p9c[] p9cVarArr) {
        boolean z;
        int A = r48Var.A();
        if ((A & 64) != 0) {
            r48Var.O(1);
            int i = (A & 31) * 3;
            int i2 = r48Var.b;
            for (p9c p9cVar : p9cVarArr) {
                r48Var.N(i2);
                p9cVar.e(i, r48Var);
                if (j != -9223372036854775807L) {
                    z = true;
                } else {
                    z = false;
                }
                u4f.p(z);
                p9cVar.a(j, 1, i, 0, null);
            }
        }
    }
}

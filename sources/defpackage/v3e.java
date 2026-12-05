package defpackage;
public abstract class v3e {
    public static void a(long j, l48 l48Var, j9c[] j9cVarArr) {
        int i;
        int i2;
        boolean z;
        while (true) {
            boolean z2 = true;
            if (l48Var.a() > 1) {
                int i3 = 0;
                while (true) {
                    if (l48Var.a() == 0) {
                        i = -1;
                        break;
                    }
                    int A = l48Var.A();
                    i3 += A;
                    if (A != 255) {
                        i = i3;
                        break;
                    }
                }
                int i4 = 0;
                while (true) {
                    if (l48Var.a() == 0) {
                        i4 = -1;
                        break;
                    }
                    int A2 = l48Var.A();
                    i4 += A2;
                    if (A2 != 255) {
                        break;
                    }
                }
                int i5 = l48Var.b + i4;
                if (i4 != -1 && i4 <= l48Var.a()) {
                    if (i == 4 && i4 >= 8) {
                        int A3 = l48Var.A();
                        int H = l48Var.H();
                        if (H == 49) {
                            i2 = l48Var.m();
                        } else {
                            i2 = 0;
                        }
                        int A4 = l48Var.A();
                        if (H == 47) {
                            l48Var.O(1);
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
                            b(j, l48Var, j9cVarArr);
                        }
                    }
                } else {
                    qnd.f("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                    i5 = l48Var.c;
                }
                l48Var.N(i5);
            } else {
                return;
            }
        }
    }

    public static void b(long j, l48 l48Var, j9c[] j9cVarArr) {
        boolean z;
        int A = l48Var.A();
        if ((A & 64) != 0) {
            l48Var.O(1);
            int i = (A & 31) * 3;
            int i2 = l48Var.b;
            for (j9c j9cVar : j9cVarArr) {
                l48Var.N(i2);
                j9cVar.e(i, l48Var);
                if (j != -9223372036854775807L) {
                    z = true;
                } else {
                    z = false;
                }
                q4f.p(z);
                j9cVar.a(j, 1, i, 0, null);
            }
        }
    }
}

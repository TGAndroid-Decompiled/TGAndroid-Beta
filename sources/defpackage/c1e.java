package defpackage;
public abstract class c1e {
    public static void a(long j, j28 j28Var, x6c[] x6cVarArr) {
        int i;
        int i2;
        boolean z;
        while (true) {
            boolean z2 = true;
            if (j28Var.a() > 1) {
                int i3 = 0;
                while (true) {
                    if (j28Var.a() == 0) {
                        i = -1;
                        break;
                    }
                    int A = j28Var.A();
                    i3 += A;
                    if (A != 255) {
                        i = i3;
                        break;
                    }
                }
                int i4 = 0;
                while (true) {
                    if (j28Var.a() == 0) {
                        i4 = -1;
                        break;
                    }
                    int A2 = j28Var.A();
                    i4 += A2;
                    if (A2 != 255) {
                        break;
                    }
                }
                int i5 = j28Var.b + i4;
                if (i4 != -1 && i4 <= j28Var.a()) {
                    if (i == 4 && i4 >= 8) {
                        int A3 = j28Var.A();
                        int H = j28Var.H();
                        if (H == 49) {
                            i2 = j28Var.m();
                        } else {
                            i2 = 0;
                        }
                        int A4 = j28Var.A();
                        if (H == 47) {
                            j28Var.O(1);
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
                            b(j, j28Var, x6cVarArr);
                        }
                    }
                } else {
                    xkd.f("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                    i5 = j28Var.c;
                }
                j28Var.N(i5);
            } else {
                return;
            }
        }
    }

    public static void b(long j, j28 j28Var, x6c[] x6cVarArr) {
        boolean z;
        int A = j28Var.A();
        if ((A & 64) != 0) {
            j28Var.O(1);
            int i = (A & 31) * 3;
            int i2 = j28Var.b;
            for (x6c x6cVar : x6cVarArr) {
                j28Var.N(i2);
                x6cVar.e(i, j28Var);
                if (j != -9223372036854775807L) {
                    z = true;
                } else {
                    z = false;
                }
                u1f.p(z);
                x6cVar.a(j, 1, i, 0, null);
            }
        }
    }
}

package defpackage;
public abstract class g1e {
    public static void a(long j, n28 n28Var, c7c[] c7cVarArr) {
        int i;
        int i2;
        boolean z;
        while (true) {
            boolean z2 = true;
            if (n28Var.a() > 1) {
                int i3 = 0;
                while (true) {
                    if (n28Var.a() == 0) {
                        i = -1;
                        break;
                    }
                    int A = n28Var.A();
                    i3 += A;
                    if (A != 255) {
                        i = i3;
                        break;
                    }
                }
                int i4 = 0;
                while (true) {
                    if (n28Var.a() == 0) {
                        i4 = -1;
                        break;
                    }
                    int A2 = n28Var.A();
                    i4 += A2;
                    if (A2 != 255) {
                        break;
                    }
                }
                int i5 = n28Var.b + i4;
                if (i4 != -1 && i4 <= n28Var.a()) {
                    if (i == 4 && i4 >= 8) {
                        int A3 = n28Var.A();
                        int H = n28Var.H();
                        if (H == 49) {
                            i2 = n28Var.m();
                        } else {
                            i2 = 0;
                        }
                        int A4 = n28Var.A();
                        if (H == 47) {
                            n28Var.O(1);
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
                            b(j, n28Var, c7cVarArr);
                        }
                    }
                } else {
                    bld.f("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                    i5 = n28Var.c;
                }
                n28Var.N(i5);
            } else {
                return;
            }
        }
    }

    public static void b(long j, n28 n28Var, c7c[] c7cVarArr) {
        boolean z;
        int A = n28Var.A();
        if ((A & 64) != 0) {
            n28Var.O(1);
            int i = (A & 31) * 3;
            int i2 = n28Var.b;
            for (c7c c7cVar : c7cVarArr) {
                n28Var.N(i2);
                c7cVar.e(i, n28Var);
                if (j != -9223372036854775807L) {
                    z = true;
                } else {
                    z = false;
                }
                y1f.p(z);
                c7cVar.a(j, 1, i, 0, null);
            }
        }
    }
}

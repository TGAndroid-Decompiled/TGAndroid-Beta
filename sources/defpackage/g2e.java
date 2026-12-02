package defpackage;
public abstract class g2e {
    public static void a(long j, d38 d38Var, v7c[] v7cVarArr) {
        int i;
        int i2;
        boolean z;
        while (true) {
            boolean z2 = true;
            if (d38Var.a() > 1) {
                int i3 = 0;
                while (true) {
                    if (d38Var.a() == 0) {
                        i = -1;
                        break;
                    }
                    int A = d38Var.A();
                    i3 += A;
                    if (A != 255) {
                        i = i3;
                        break;
                    }
                }
                int i4 = 0;
                while (true) {
                    if (d38Var.a() == 0) {
                        i4 = -1;
                        break;
                    }
                    int A2 = d38Var.A();
                    i4 += A2;
                    if (A2 != 255) {
                        break;
                    }
                }
                int i5 = d38Var.b + i4;
                if (i4 != -1 && i4 <= d38Var.a()) {
                    if (i == 4 && i4 >= 8) {
                        int A3 = d38Var.A();
                        int H = d38Var.H();
                        if (H == 49) {
                            i2 = d38Var.m();
                        } else {
                            i2 = 0;
                        }
                        int A4 = d38Var.A();
                        if (H == 47) {
                            d38Var.O(1);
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
                            b(j, d38Var, v7cVarArr);
                        }
                    }
                } else {
                    bmd.f("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                    i5 = d38Var.c;
                }
                d38Var.N(i5);
            } else {
                return;
            }
        }
    }

    public static void b(long j, d38 d38Var, v7c[] v7cVarArr) {
        boolean z;
        int A = d38Var.A();
        if ((A & 64) != 0) {
            d38Var.O(1);
            int i = (A & 31) * 3;
            int i2 = d38Var.b;
            for (v7c v7cVar : v7cVarArr) {
                d38Var.N(i2);
                v7cVar.e(i, d38Var);
                if (j != -9223372036854775807L) {
                    z = true;
                } else {
                    z = false;
                }
                w2f.p(z);
                v7cVar.a(j, 1, i, 0, null);
            }
        }
    }
}

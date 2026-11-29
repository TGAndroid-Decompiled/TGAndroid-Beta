package defpackage;
public abstract class tyd {
    public static void a(long j, n08 n08Var, y4c[] y4cVarArr) {
        int i;
        int i2;
        boolean z;
        while (true) {
            boolean z2 = true;
            if (n08Var.a() > 1) {
                int i3 = 0;
                while (true) {
                    if (n08Var.a() == 0) {
                        i = -1;
                        break;
                    }
                    int A = n08Var.A();
                    i3 += A;
                    if (A != 255) {
                        i = i3;
                        break;
                    }
                }
                int i4 = 0;
                while (true) {
                    if (n08Var.a() == 0) {
                        i4 = -1;
                        break;
                    }
                    int A2 = n08Var.A();
                    i4 += A2;
                    if (A2 != 255) {
                        break;
                    }
                }
                int i5 = n08Var.b + i4;
                if (i4 != -1 && i4 <= n08Var.a()) {
                    if (i == 4 && i4 >= 8) {
                        int A3 = n08Var.A();
                        int H = n08Var.H();
                        if (H == 49) {
                            i2 = n08Var.m();
                        } else {
                            i2 = 0;
                        }
                        int A4 = n08Var.A();
                        if (H == 47) {
                            n08Var.O(1);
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
                            b(j, n08Var, y4cVarArr);
                        }
                    }
                } else {
                    rid.f("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                    i5 = n08Var.c;
                }
                n08Var.N(i5);
            } else {
                return;
            }
        }
    }

    public static void b(long j, n08 n08Var, y4c[] y4cVarArr) {
        boolean z;
        int A = n08Var.A();
        if ((A & 64) != 0) {
            n08Var.O(1);
            int i = (A & 31) * 3;
            int i2 = n08Var.b;
            for (y4c y4cVar : y4cVarArr) {
                n08Var.N(i2);
                y4cVar.e(i, n08Var);
                if (j != -9223372036854775807L) {
                    z = true;
                } else {
                    z = false;
                }
                kze.p(z);
                y4cVar.a(j, 1, i, 0, null);
            }
        }
    }
}

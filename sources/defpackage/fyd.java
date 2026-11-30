package defpackage;
public abstract class fyd {
    public static void a(long j, b08 b08Var, o4c[] o4cVarArr) {
        int i;
        int i2;
        boolean z;
        while (true) {
            boolean z2 = true;
            if (b08Var.a() > 1) {
                int i3 = 0;
                while (true) {
                    if (b08Var.a() == 0) {
                        i = -1;
                        break;
                    }
                    int A = b08Var.A();
                    i3 += A;
                    if (A != 255) {
                        i = i3;
                        break;
                    }
                }
                int i4 = 0;
                while (true) {
                    if (b08Var.a() == 0) {
                        i4 = -1;
                        break;
                    }
                    int A2 = b08Var.A();
                    i4 += A2;
                    if (A2 != 255) {
                        break;
                    }
                }
                int i5 = b08Var.b + i4;
                if (i4 != -1 && i4 <= b08Var.a()) {
                    if (i == 4 && i4 >= 8) {
                        int A3 = b08Var.A();
                        int H = b08Var.H();
                        if (H == 49) {
                            i2 = b08Var.m();
                        } else {
                            i2 = 0;
                        }
                        int A4 = b08Var.A();
                        if (H == 47) {
                            b08Var.O(1);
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
                            b(j, b08Var, o4cVarArr);
                        }
                    }
                } else {
                    bid.f("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                    i5 = b08Var.c;
                }
                b08Var.N(i5);
            } else {
                return;
            }
        }
    }

    public static void b(long j, b08 b08Var, o4c[] o4cVarArr) {
        boolean z;
        int A = b08Var.A();
        if ((A & 64) != 0) {
            b08Var.O(1);
            int i = (A & 31) * 3;
            int i2 = b08Var.b;
            for (o4c o4cVar : o4cVarArr) {
                b08Var.N(i2);
                o4cVar.e(i, b08Var);
                if (j != -9223372036854775807L) {
                    z = true;
                } else {
                    z = false;
                }
                yye.p(z);
                o4cVar.a(j, 1, i, 0, null);
            }
        }
    }
}

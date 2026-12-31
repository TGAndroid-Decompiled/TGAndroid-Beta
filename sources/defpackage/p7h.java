package defpackage;
public abstract class p7h {
    public static void a(long j, h48 h48Var, m8f[] m8fVarArr) {
        int i;
        int i2;
        boolean z;
        while (true) {
            boolean z2 = true;
            if (h48Var.a() > 1) {
                int i3 = 0;
                while (true) {
                    if (h48Var.a() == 0) {
                        i = -1;
                        break;
                    }
                    int A = h48Var.A();
                    i3 += A;
                    if (A != 255) {
                        i = i3;
                        break;
                    }
                }
                int i4 = 0;
                while (true) {
                    if (h48Var.a() == 0) {
                        i4 = -1;
                        break;
                    }
                    int A2 = h48Var.A();
                    i4 += A2;
                    if (A2 != 255) {
                        break;
                    }
                }
                int i5 = h48Var.b + i4;
                if (i4 != -1 && i4 <= h48Var.a()) {
                    if (i == 4 && i4 >= 8) {
                        int A3 = h48Var.A();
                        int H = h48Var.H();
                        if (H == 49) {
                            i2 = h48Var.m();
                        } else {
                            i2 = 0;
                        }
                        int A4 = h48Var.A();
                        if (H == 47) {
                            h48Var.O(1);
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
                            b(j, h48Var, m8fVarArr);
                        }
                    }
                } else {
                    log.g("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                    i5 = h48Var.c;
                }
                h48Var.N(i5);
            } else {
                return;
            }
        }
    }

    public static void b(long j, h48 h48Var, m8f[] m8fVarArr) {
        boolean z;
        int A = h48Var.A();
        if ((A & 64) != 0) {
            h48Var.O(1);
            int i = (A & 31) * 3;
            int i2 = h48Var.b;
            for (m8f m8fVar : m8fVarArr) {
                h48Var.N(i2);
                m8fVar.e(i, h48Var);
                if (j != -9223372036854775807L) {
                    z = true;
                } else {
                    z = false;
                }
                a7i.q(z);
                m8fVar.a(j, 1, i, 0, null);
            }
        }
    }
}

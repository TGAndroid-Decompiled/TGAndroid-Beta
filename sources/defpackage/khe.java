package defpackage;
public abstract class khe {
    public static void a(long j, jd8 jd8Var, rkc[] rkcVarArr) {
        int i;
        int i2;
        boolean z;
        while (true) {
            boolean z2 = true;
            if (jd8Var.a() > 1) {
                int i3 = 0;
                while (true) {
                    if (jd8Var.a() == 0) {
                        i = -1;
                        break;
                    }
                    int A = jd8Var.A();
                    i3 += A;
                    if (A != 255) {
                        i = i3;
                        break;
                    }
                }
                int i4 = 0;
                while (true) {
                    if (jd8Var.a() == 0) {
                        i4 = -1;
                        break;
                    }
                    int A2 = jd8Var.A();
                    i4 += A2;
                    if (A2 != 255) {
                        break;
                    }
                }
                int i5 = jd8Var.b + i4;
                if (i4 != -1 && i4 <= jd8Var.a()) {
                    if (i == 4 && i4 >= 8) {
                        int A3 = jd8Var.A();
                        int H = jd8Var.H();
                        if (H == 49) {
                            i2 = jd8Var.m();
                        } else {
                            i2 = 0;
                        }
                        int A4 = jd8Var.A();
                        if (H == 47) {
                            jd8Var.O(1);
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
                            b(j, jd8Var, rkcVarArr);
                        }
                    }
                } else {
                    v0e.g("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                    i5 = jd8Var.c;
                }
                jd8Var.N(i5);
            } else {
                return;
            }
        }
    }

    public static void b(long j, jd8 jd8Var, rkc[] rkcVarArr) {
        boolean z;
        int A = jd8Var.A();
        if ((A & 64) != 0) {
            jd8Var.O(1);
            int i = (A & 31) * 3;
            int i2 = jd8Var.b;
            for (rkc rkcVar : rkcVarArr) {
                jd8Var.N(i2);
                rkcVar.e(i, jd8Var);
                if (j != -9223372036854775807L) {
                    z = true;
                } else {
                    z = false;
                }
                nif.q(z);
                rkcVar.a(j, 1, i, 0, null);
            }
        }
    }
}

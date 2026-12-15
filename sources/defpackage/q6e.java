package defpackage;
public abstract class q6e {
    public static void a(long j, t68 t68Var, fcc[] fccVarArr) {
        int i;
        int i2;
        boolean z;
        while (true) {
            boolean z2 = true;
            if (t68Var.a() > 1) {
                int i3 = 0;
                while (true) {
                    if (t68Var.a() == 0) {
                        i = -1;
                        break;
                    }
                    int A = t68Var.A();
                    i3 += A;
                    if (A != 255) {
                        i = i3;
                        break;
                    }
                }
                int i4 = 0;
                while (true) {
                    if (t68Var.a() == 0) {
                        i4 = -1;
                        break;
                    }
                    int A2 = t68Var.A();
                    i4 += A2;
                    if (A2 != 255) {
                        break;
                    }
                }
                int i5 = t68Var.b + i4;
                if (i4 != -1 && i4 <= t68Var.a()) {
                    if (i == 4 && i4 >= 8) {
                        int A3 = t68Var.A();
                        int H = t68Var.H();
                        if (H == 49) {
                            i2 = t68Var.m();
                        } else {
                            i2 = 0;
                        }
                        int A4 = t68Var.A();
                        if (H == 47) {
                            t68Var.O(1);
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
                            b(j, t68Var, fccVarArr);
                        }
                    }
                } else {
                    lqd.f("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                    i5 = t68Var.c;
                }
                t68Var.N(i5);
            } else {
                return;
            }
        }
    }

    public static void b(long j, t68 t68Var, fcc[] fccVarArr) {
        boolean z;
        int A = t68Var.A();
        if ((A & 64) != 0) {
            t68Var.O(1);
            int i = (A & 31) * 3;
            int i2 = t68Var.b;
            for (fcc fccVar : fccVarArr) {
                t68Var.N(i2);
                fccVar.e(i, t68Var);
                if (j != -9223372036854775807L) {
                    z = true;
                } else {
                    z = false;
                }
                m7f.p(z);
                fccVar.a(j, 1, i, 0, null);
            }
        }
    }
}

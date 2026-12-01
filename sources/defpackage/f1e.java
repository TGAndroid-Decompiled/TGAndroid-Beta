package defpackage;
public abstract class f1e {
    public static void a(long j, m28 m28Var, a7c[] a7cVarArr) {
        int i;
        int i2;
        boolean z;
        while (true) {
            boolean z2 = true;
            if (m28Var.a() > 1) {
                int i3 = 0;
                while (true) {
                    if (m28Var.a() == 0) {
                        i = -1;
                        break;
                    }
                    int A = m28Var.A();
                    i3 += A;
                    if (A != 255) {
                        i = i3;
                        break;
                    }
                }
                int i4 = 0;
                while (true) {
                    if (m28Var.a() == 0) {
                        i4 = -1;
                        break;
                    }
                    int A2 = m28Var.A();
                    i4 += A2;
                    if (A2 != 255) {
                        break;
                    }
                }
                int i5 = m28Var.b + i4;
                if (i4 != -1 && i4 <= m28Var.a()) {
                    if (i == 4 && i4 >= 8) {
                        int A3 = m28Var.A();
                        int H = m28Var.H();
                        if (H == 49) {
                            i2 = m28Var.m();
                        } else {
                            i2 = 0;
                        }
                        int A4 = m28Var.A();
                        if (H == 47) {
                            m28Var.O(1);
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
                            b(j, m28Var, a7cVarArr);
                        }
                    }
                } else {
                    ald.f("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                    i5 = m28Var.c;
                }
                m28Var.N(i5);
            } else {
                return;
            }
        }
    }

    public static void b(long j, m28 m28Var, a7c[] a7cVarArr) {
        boolean z;
        int A = m28Var.A();
        if ((A & 64) != 0) {
            m28Var.O(1);
            int i = (A & 31) * 3;
            int i2 = m28Var.b;
            for (a7c a7cVar : a7cVarArr) {
                m28Var.N(i2);
                a7cVar.e(i, m28Var);
                if (j != -9223372036854775807L) {
                    z = true;
                } else {
                    z = false;
                }
                x1f.p(z);
                a7cVar.a(j, 1, i, 0, null);
            }
        }
    }
}

package defpackage;
public abstract class eue {
    public static boolean a(r48 r48Var, kn4 kn4Var, int i, z21 z21Var) {
        boolean z;
        boolean z2;
        boolean z3;
        long C = r48Var.C();
        long j = C >>> 16;
        if (j != i) {
            return false;
        }
        if ((j & 1) == 1) {
            z = true;
        } else {
            z = false;
        }
        int i2 = (int) ((C >> 12) & 15);
        int i3 = (int) ((C >> 8) & 15);
        int i4 = (int) ((C >> 4) & 15);
        int i5 = (int) ((C >> 1) & 7);
        if ((C & 1) == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (i4 <= 7) {
            if (i4 != kn4Var.g - 1) {
                return false;
            }
        } else if (i4 > 10 || kn4Var.g != 2) {
            return false;
        }
        if ((i5 != 0 && i5 != kn4Var.i) || z2) {
            return false;
        }
        try {
            long I = r48Var.I();
            if (!z) {
                I *= kn4Var.b;
            }
            long j2 = kn4Var.j;
            if (j2 != 0 && I > j2) {
                return false;
            }
            z21Var.a = I;
            int b = b(i2, r48Var);
            long j3 = kn4Var.j;
            if (j3 != 0 && I + b < j3) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (b == -1) {
                return false;
            }
            if ((!z3 && b < kn4Var.a) || b > kn4Var.b) {
                return false;
            }
            int i6 = kn4Var.e;
            if (i3 != 0) {
                if (i3 <= 11) {
                    if (i3 != kn4Var.f) {
                        return false;
                    }
                } else if (i3 == 12) {
                    if (r48Var.A() * 1000 != i6) {
                        return false;
                    }
                } else if (i3 > 14) {
                    return false;
                } else {
                    int H = r48Var.H();
                    if (i3 == 14) {
                        H *= 10;
                    }
                    if (H != i6) {
                        return false;
                    }
                }
            }
            int A = r48Var.A();
            int i7 = r48Var.b;
            byte[] bArr = r48Var.a;
            int i8 = i7 - 1;
            int i9 = 0;
            for (int i10 = r48Var.b; i10 < i8; i10++) {
                i9 = dkc.l[i9 ^ (bArr[i10] & 255)];
            }
            String str = dkc.a;
            if (A != i9) {
                return false;
            }
            if (r48Var.a() != 0) {
                int j4 = r48Var.j();
                if ((j4 & 128) != 0) {
                    return false;
                }
                int i11 = (j4 & 126) >> 1;
                if ((i11 >= 2 && i11 <= 7) || (i11 >= 13 && i11 <= 31)) {
                    vnd.e("FlacFrameReader", "Ignoring frame where first subframe has a reserved type: " + i11);
                    return false;
                }
            }
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public static int b(int i, r48 r48Var) {
        int i2;
        int i3;
        int A;
        switch (i) {
            case 1:
                return 192;
            case 2:
            case 3:
            case 4:
            case 5:
                i2 = i - 2;
                i3 = 576;
                return i3 << i2;
            case 6:
                A = r48Var.A();
                return A + 1;
            case 7:
                A = r48Var.H();
                return A + 1;
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                i2 = i - 8;
                i3 = 256;
                return i3 << i2;
            default:
                return -1;
        }
    }
}

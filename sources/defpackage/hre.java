package defpackage;
public abstract class hre {
    public static boolean a(j28 j28Var, em4 em4Var, int i, h21 h21Var) {
        boolean z;
        boolean z2;
        boolean z3;
        long C = j28Var.C();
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
            if (i4 != em4Var.g - 1) {
                return false;
            }
        } else if (i4 > 10 || em4Var.g != 2) {
            return false;
        }
        if ((i5 != 0 && i5 != em4Var.i) || z2) {
            return false;
        }
        try {
            long I = j28Var.I();
            if (!z) {
                I *= em4Var.b;
            }
            long j2 = em4Var.j;
            if (j2 != 0 && I > j2) {
                return false;
            }
            h21Var.a = I;
            int b = b(i2, j28Var);
            long j3 = em4Var.j;
            if (j3 != 0 && I + b < j3) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (b == -1) {
                return false;
            }
            if ((!z3 && b < em4Var.a) || b > em4Var.b) {
                return false;
            }
            int i6 = em4Var.e;
            if (i3 != 0) {
                if (i3 <= 11) {
                    if (i3 != em4Var.f) {
                        return false;
                    }
                } else if (i3 == 12) {
                    if (j28Var.A() * 1000 != i6) {
                        return false;
                    }
                } else if (i3 > 14) {
                    return false;
                } else {
                    int H = j28Var.H();
                    if (i3 == 14) {
                        H *= 10;
                    }
                    if (H != i6) {
                        return false;
                    }
                }
            }
            int A = j28Var.A();
            int i7 = j28Var.b;
            byte[] bArr = j28Var.a;
            int i8 = i7 - 1;
            int i9 = 0;
            for (int i10 = j28Var.b; i10 < i8; i10++) {
                i9 = ghc.l[i9 ^ (bArr[i10] & 255)];
            }
            String str = ghc.a;
            if (A != i9) {
                return false;
            }
            if (j28Var.a() != 0) {
                int j4 = j28Var.j();
                if ((j4 & 128) != 0) {
                    return false;
                }
                int i11 = (j4 & 126) >> 1;
                if ((i11 >= 2 && i11 <= 7) || (i11 >= 13 && i11 <= 31)) {
                    xkd.e("FlacFrameReader", "Ignoring frame where first subframe has a reserved type: " + i11);
                    return false;
                }
            }
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public static int b(int i, j28 j28Var) {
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
                A = j28Var.A();
                return A + 1;
            case 7:
                A = j28Var.H();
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

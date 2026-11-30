package defpackage;

import java.util.Collections;
import java.util.List;
public final class ci5 {
    public final List a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final int j;
    public final int k;
    public final float l;
    public final int m;
    public final String n;
    public final a3d o;

    public ci5(List list, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, float f, int i11, String str, a3d a3dVar) {
        this.a = list;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = i5;
        this.g = i6;
        this.h = i7;
        this.i = i8;
        this.j = i9;
        this.k = i10;
        this.l = f;
        this.m = i11;
        this.n = str;
        this.o = a3dVar;
    }

    public static ci5 a(i18 i18Var, boolean z, a3d a3dVar) {
        String str;
        boolean z2;
        List singletonList;
        g30 h;
        int i;
        int i2 = 4;
        try {
            if (z) {
                i18Var.O(4);
            } else {
                i18Var.O(21);
            }
            int A = i18Var.A() & 3;
            int A2 = i18Var.A();
            int i3 = i18Var.b;
            int i4 = 0;
            int i5 = 0;
            int i6 = 0;
            while (true) {
                z2 = true;
                if (i5 >= A2) {
                    break;
                }
                i18Var.O(1);
                int H = i18Var.H();
                for (int i7 = 0; i7 < H; i7++) {
                    int H2 = i18Var.H();
                    i6 += H2 + 4;
                    i18Var.O(H2);
                }
                i5++;
            }
            i18Var.N(i3);
            byte[] bArr = new byte[i6];
            a3d a3dVar2 = a3dVar;
            int i8 = -1;
            int i9 = -1;
            int i10 = -1;
            int i11 = -1;
            int i12 = -1;
            int i13 = -1;
            int i14 = -1;
            int i15 = -1;
            int i16 = -1;
            int i17 = -1;
            float f = 1.0f;
            String str2 = null;
            int i18 = 0;
            int i19 = 0;
            while (i18 < A2) {
                int A3 = i18Var.A() & 63;
                int H3 = i18Var.H();
                int i20 = i4;
                a3d a3dVar3 = a3dVar2;
                while (i20 < H3) {
                    boolean z3 = z2;
                    int H4 = i18Var.H();
                    int i21 = A;
                    System.arraycopy(hkd.a, i4, bArr, i19, i2);
                    int i22 = i19 + 4;
                    System.arraycopy(i18Var.a, i18Var.b, bArr, i22, H4);
                    if (A3 == 32 && i20 == 0) {
                        a3dVar3 = hkd.j(i22, i22 + H4, bArr);
                    } else {
                        if (A3 == 33 && i20 == 0) {
                            pm7 i23 = hkd.i(bArr, i22, i22 + H4, a3dVar3);
                            i8 = i23.a + 1;
                            i9 = i23.g;
                            int i24 = i23.h;
                            i11 = i23.c + 8;
                            i12 = i23.d + 8;
                            int i25 = i23.k;
                            i10 = i24;
                            int i26 = i23.l;
                            int i27 = i23.m;
                            float f2 = i23.i;
                            int i28 = i23.j;
                            mm7 mm7Var = i23.b;
                            if (mm7Var != null) {
                                i = i28;
                                str2 = bl2.a(mm7Var.a, mm7Var.c, mm7Var.d, mm7Var.f, mm7Var.b, mm7Var.e);
                            } else {
                                i = i28;
                            }
                            i17 = i;
                            f = f2;
                            i15 = i27;
                            i14 = i26;
                            i13 = i25;
                        } else if (A3 == 39 && i20 == 0 && (h = hkd.h(i22, i22 + H4, bArr)) != null && a3dVar3 != null) {
                            i4 = 0;
                            if (h.a == ((lm7) ((sq5) a3dVar3.b).get(0)).b) {
                                i16 = 4;
                            } else {
                                i16 = 5;
                            }
                        }
                        i4 = 0;
                    }
                    i19 = i22 + H4;
                    i18Var.O(H4);
                    i20++;
                    z2 = z3;
                    A = i21;
                    i2 = 4;
                }
                i18++;
                a3dVar2 = a3dVar3;
                i2 = 4;
            }
            int i29 = A;
            if (i6 == 0) {
                singletonList = Collections.EMPTY_LIST;
            } else {
                singletonList = Collections.singletonList(bArr);
            }
            return new ci5(singletonList, i29 + 1, i8, i9, i10, i11, i12, i13, i14, i15, i16, f, i17, str2, a3dVar2);
        } catch (ArrayIndexOutOfBoundsException e) {
            if (z) {
                str = "L-HEVC config";
            } else {
                str = "HEVC config";
            }
            throw l18.a("Error parsing".concat(str), e);
        }
    }
}

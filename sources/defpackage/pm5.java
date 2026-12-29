package defpackage;

import java.util.Collections;
import java.util.List;
public final class pm5 {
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
    public final zzf o;

    public pm5(List list, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, float f, int i11, String str, zzf zzfVar) {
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
        this.o = zzfVar;
    }

    public static pm5 a(r88 r88Var, boolean z, zzf zzfVar) {
        String str;
        boolean z2;
        List singletonList;
        i50 h;
        int i;
        int i2 = 4;
        try {
            if (z) {
                r88Var.O(4);
            } else {
                r88Var.O(21);
            }
            int A = r88Var.A() & 3;
            int A2 = r88Var.A();
            int i3 = r88Var.b;
            int i4 = 0;
            int i5 = 0;
            int i6 = 0;
            while (true) {
                z2 = true;
                if (i5 >= A2) {
                    break;
                }
                r88Var.O(1);
                int H = r88Var.H();
                for (int i7 = 0; i7 < H; i7++) {
                    int H2 = r88Var.H();
                    i6 += H2 + 4;
                    r88Var.O(H2);
                }
                i5++;
            }
            r88Var.N(i3);
            byte[] bArr = new byte[i6];
            zzf zzfVar2 = zzfVar;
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
                int A3 = r88Var.A() & 63;
                int H3 = r88Var.H();
                int i20 = i4;
                zzf zzfVar3 = zzfVar2;
                while (i20 < H3) {
                    boolean z3 = z2;
                    int H4 = r88Var.H();
                    int i21 = A;
                    System.arraycopy(thg.a, i4, bArr, i19, i2);
                    int i22 = i19 + 4;
                    System.arraycopy(r88Var.a, r88Var.b, bArr, i22, H4);
                    if (A3 == 32 && i20 == 0) {
                        zzfVar3 = thg.j(i22, i22 + H4, bArr);
                    } else {
                        if (A3 == 33 && i20 == 0) {
                            es7 i23 = thg.i(bArr, i22, i22 + H4, zzfVar3);
                            i8 = i23.a + 1;
                            i9 = i23.h;
                            int i24 = i23.i;
                            i11 = i23.d + 8;
                            i12 = i23.e + 8;
                            int i25 = i23.l;
                            i10 = i24;
                            int i26 = i23.m;
                            int i27 = i23.n;
                            float f2 = i23.j;
                            int i28 = i23.k;
                            bs7 bs7Var = i23.b;
                            if (bs7Var != null) {
                                i = i28;
                                str2 = mm2.a(bs7Var.a, bs7Var.c, bs7Var.d, bs7Var.f, bs7Var.b, bs7Var.e);
                            } else {
                                i = i28;
                            }
                            i17 = i;
                            f = f2;
                            i15 = i27;
                            i14 = i26;
                            i13 = i25;
                        } else if (A3 == 39 && i20 == 0 && (h = thg.h(i22, i22 + H4, bArr)) != null && zzfVar3 != null) {
                            i4 = 0;
                            if (h.a == ((as7) ((fv5) zzfVar3.b).get(0)).b) {
                                i16 = 4;
                            } else {
                                i16 = 5;
                            }
                        }
                        i4 = 0;
                    }
                    i19 = i22 + H4;
                    r88Var.O(H4);
                    i20++;
                    z2 = z3;
                    A = i21;
                    i2 = 4;
                }
                i18++;
                zzfVar2 = zzfVar3;
                i2 = 4;
            }
            int i29 = A;
            if (i6 == 0) {
                singletonList = Collections.EMPTY_LIST;
            } else {
                singletonList = Collections.singletonList(bArr);
            }
            return new pm5(singletonList, i29 + 1, i8, i9, i10, i11, i12, i13, i14, i15, i16, f, i17, str2, zzfVar2);
        } catch (ArrayIndexOutOfBoundsException e) {
            if (z) {
                str = "L-HEVC config";
            } else {
                str = "HEVC config";
            }
            throw u88.a("Error parsing".concat(str), e);
        }
    }
}

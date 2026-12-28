package defpackage;
public abstract class ibg {
    public static final int[] a = {4, 6, 6, 8, 8, 8, 8, 8, 8, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12};

    public static void a(ol0 ol0Var, int i, int i2) {
        for (int i3 = 0; i3 < i2; i3 += 2) {
            int i4 = i - i3;
            int i5 = i4;
            while (true) {
                int i6 = i + i3;
                if (i5 <= i6) {
                    ol0Var.d(i5, i4);
                    ol0Var.d(i5, i6);
                    ol0Var.d(i4, i5);
                    ol0Var.d(i6, i5);
                    i5++;
                }
            }
        }
        int i7 = i - i2;
        ol0Var.d(i7, i7);
        int i8 = i7 + 1;
        ol0Var.d(i8, i7);
        ol0Var.d(i7, i8);
        int i9 = i + i2;
        ol0Var.d(i9, i7);
        ol0Var.d(i9, i8);
        ol0Var.d(i9, i9 - 1);
    }

    public static nl0 b(nl0 nl0Var, int i, int i2) {
        d05 d05Var;
        int i3;
        int i4 = nl0Var.b / i2;
        if (i2 != 4) {
            if (i2 != 6) {
                if (i2 != 8) {
                    if (i2 != 10) {
                        if (i2 == 12) {
                            d05Var = d05.h;
                        } else {
                            ji6.l(emb.j(i2, "Unsupported word size "));
                            return null;
                        }
                    } else {
                        d05Var = d05.i;
                    }
                } else {
                    d05Var = d05.m;
                }
            } else {
                d05Var = d05.j;
            }
        } else {
            d05Var = d05.k;
        }
        dy3 dy3Var = new dy3(d05Var);
        int i5 = i / i2;
        int[] iArr = new int[i5];
        int i6 = nl0Var.b / i2;
        for (int i7 = 0; i7 < i6; i7++) {
            int i8 = 0;
            for (int i9 = 0; i9 < i2; i9++) {
                if (nl0Var.d((i7 * i2) + i9)) {
                    i3 = 1 << ((i2 - i9) - 1);
                } else {
                    i3 = 0;
                }
                i8 |= i3;
            }
            iArr[i7] = i8;
        }
        dy3Var.k(iArr, i5 - i4);
        nl0 nl0Var2 = new nl0();
        nl0Var2.b(0, i % i2);
        for (int i10 = 0; i10 < i5; i10++) {
            nl0Var2.b(iArr[i10], i2);
        }
        return nl0Var2;
    }

    public static nl0 c(nl0 nl0Var, int i) {
        nl0 nl0Var2 = new nl0();
        int i2 = nl0Var.b;
        int i3 = (1 << i) - 2;
        int i4 = 0;
        while (i4 < i2) {
            int i5 = 0;
            for (int i6 = 0; i6 < i; i6++) {
                int i7 = i4 + i6;
                if (i7 >= i2 || nl0Var.d(i7)) {
                    i5 |= 1 << ((i - 1) - i6);
                }
            }
            int i8 = i5 & i3;
            if (i8 == i3) {
                nl0Var2.b(i8, i);
            } else if (i8 == 0) {
                nl0Var2.b(i5 | 1, i);
            } else {
                nl0Var2.b(i5, i);
                i4 += i;
            }
            i4--;
            i4 += i;
        }
        return nl0Var2;
    }
}

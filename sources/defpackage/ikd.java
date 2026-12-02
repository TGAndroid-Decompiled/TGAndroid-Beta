package defpackage;
public abstract class ikd {
    public static final int[] a = {4, 6, 6, 8, 8, 8, 8, 8, 8, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12};

    public static void a(pk0 pk0Var, int i, int i2) {
        for (int i3 = 0; i3 < i2; i3 += 2) {
            int i4 = i - i3;
            int i5 = i4;
            while (true) {
                int i6 = i + i3;
                if (i5 <= i6) {
                    pk0Var.c(i5, i4);
                    pk0Var.c(i5, i6);
                    pk0Var.c(i4, i5);
                    pk0Var.c(i6, i5);
                    i5++;
                }
            }
        }
        int i7 = i - i2;
        pk0Var.c(i7, i7);
        int i8 = i7 + 1;
        pk0Var.c(i8, i7);
        pk0Var.c(i7, i8);
        int i9 = i + i2;
        pk0Var.c(i9, i7);
        pk0Var.c(i9, i8);
        pk0Var.c(i9, i9 - 1);
    }

    public static ok0 b(ok0 ok0Var, int i, int i2) {
        ux4 ux4Var;
        int i3;
        int i4 = ok0Var.b / i2;
        if (i2 != 4) {
            if (i2 != 6) {
                if (i2 != 8) {
                    if (i2 != 10) {
                        if (i2 == 12) {
                            ux4Var = ux4.h;
                        } else {
                            of6.i(dn9.k(i2, "Unsupported word size "));
                            return null;
                        }
                    } else {
                        ux4Var = ux4.i;
                    }
                } else {
                    ux4Var = ux4.m;
                }
            } else {
                ux4Var = ux4.j;
            }
        } else {
            ux4Var = ux4.k;
        }
        tp4 tp4Var = new tp4(ux4Var);
        int i5 = i / i2;
        int[] iArr = new int[i5];
        int i6 = ok0Var.b / i2;
        for (int i7 = 0; i7 < i6; i7++) {
            int i8 = 0;
            for (int i9 = 0; i9 < i2; i9++) {
                if (ok0Var.d((i7 * i2) + i9)) {
                    i3 = 1 << ((i2 - i9) - 1);
                } else {
                    i3 = 0;
                }
                i8 |= i3;
            }
            iArr[i7] = i8;
        }
        tp4Var.W(iArr, i5 - i4);
        ok0 ok0Var2 = new ok0();
        ok0Var2.b(0, i % i2);
        for (int i10 = 0; i10 < i5; i10++) {
            ok0Var2.b(iArr[i10], i2);
        }
        return ok0Var2;
    }

    public static ok0 c(ok0 ok0Var, int i) {
        ok0 ok0Var2 = new ok0();
        int i2 = ok0Var.b;
        int i3 = (1 << i) - 2;
        int i4 = 0;
        while (i4 < i2) {
            int i5 = 0;
            for (int i6 = 0; i6 < i; i6++) {
                int i7 = i4 + i6;
                if (i7 >= i2 || ok0Var.d(i7)) {
                    i5 |= 1 << ((i - 1) - i6);
                }
            }
            int i8 = i5 & i3;
            if (i8 == i3) {
                ok0Var2.b(i8, i);
            } else if (i8 == 0) {
                ok0Var2.b(i5 | 1, i);
            } else {
                ok0Var2.b(i5, i);
                i4 += i;
            }
            i4--;
            i4 += i;
        }
        return ok0Var2;
    }
}

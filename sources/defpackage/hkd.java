package defpackage;

import java.util.Arrays;
public abstract class hkd {
    public static lv4[] a(lv4[] lv4VarArr, lv4[] lv4VarArr2, long[] jArr) {
        lv4[] lv4VarArr3 = (lv4[]) lv4VarArr2.clone();
        Arrays.sort(lv4VarArr3, new i13((byte) 22));
        long[] jArr2 = new long[lv4VarArr3.length];
        for (int i = 0; i < lv4VarArr3.length; i++) {
            jArr2[i] = lv4VarArr3[i].b();
        }
        lv4[] lv4VarArr4 = new lv4[lv4VarArr.length];
        int i2 = 0;
        boolean z = false;
        for (lv4 lv4Var : lv4VarArr) {
            long b = lv4Var.b();
            int binarySearch = Arrays.binarySearch(jArr2, b);
            if (binarySearch >= 0) {
                if (lv4Var.c(lv4VarArr3[binarySearch])) {
                    lv4VarArr3[binarySearch] = lv4Var;
                }
                z = true;
            } else {
                if (Arrays.binarySearch(jArr, b) >= 0) {
                    lv4VarArr4[i2] = lv4Var;
                    i2++;
                }
                z = true;
            }
        }
        lv4[] lv4VarArr5 = new lv4[lv4VarArr3.length];
        int i3 = 0;
        for (lv4 lv4Var2 : lv4VarArr3) {
            if (Arrays.binarySearch(jArr, lv4Var2.b()) >= 0) {
                lv4VarArr5[i3] = lv4Var2;
                i3++;
            }
        }
        i13 i13Var = lv4.k;
        Arrays.sort(lv4VarArr5, 0, i3, i13Var);
        if (!z) {
            for (int i4 = 0; i4 < i3; i4++) {
                lv4 lv4Var3 = lv4VarArr5[i4];
                int binarySearch2 = Arrays.binarySearch(lv4VarArr, lv4Var3, i13Var);
                if (binarySearch2 >= 0 && lv4VarArr[binarySearch2] == lv4Var3) {
                }
            }
            return lv4VarArr;
        }
        return kw4.e(lv4VarArr4, i2, lv4VarArr5, 0, i3);
    }
}

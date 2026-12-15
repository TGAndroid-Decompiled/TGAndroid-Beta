package defpackage;

import java.util.Arrays;
public abstract class spd {
    public static lx4[] a(lx4[] lx4VarArr, lx4[] lx4VarArr2, long[] jArr) {
        lx4[] lx4VarArr3 = (lx4[]) lx4VarArr2.clone();
        Arrays.sort(lx4VarArr3, new v23((byte) 22));
        long[] jArr2 = new long[lx4VarArr3.length];
        for (int i = 0; i < lx4VarArr3.length; i++) {
            jArr2[i] = lx4VarArr3[i].b();
        }
        lx4[] lx4VarArr4 = new lx4[lx4VarArr.length];
        int i2 = 0;
        boolean z = false;
        for (lx4 lx4Var : lx4VarArr) {
            long b = lx4Var.b();
            int binarySearch = Arrays.binarySearch(jArr2, b);
            if (binarySearch >= 0) {
                if (lx4Var.c(lx4VarArr3[binarySearch])) {
                    lx4VarArr3[binarySearch] = lx4Var;
                }
                z = true;
            } else {
                if (Arrays.binarySearch(jArr, b) >= 0) {
                    lx4VarArr4[i2] = lx4Var;
                    i2++;
                }
                z = true;
            }
        }
        lx4[] lx4VarArr5 = new lx4[lx4VarArr3.length];
        int i3 = 0;
        for (lx4 lx4Var2 : lx4VarArr3) {
            if (Arrays.binarySearch(jArr, lx4Var2.b()) >= 0) {
                lx4VarArr5[i3] = lx4Var2;
                i3++;
            }
        }
        v23 v23Var = lx4.k;
        Arrays.sort(lx4VarArr5, 0, i3, v23Var);
        if (!z) {
            for (int i4 = 0; i4 < i3; i4++) {
                lx4 lx4Var3 = lx4VarArr5[i4];
                int binarySearch2 = Arrays.binarySearch(lx4VarArr, lx4Var3, v23Var);
                if (binarySearch2 >= 0 && lx4VarArr[binarySearch2] == lx4Var3) {
                }
            }
            return lx4VarArr;
        }
        return my4.e(lx4VarArr4, i2, lx4VarArr5, 0, i3);
    }
}

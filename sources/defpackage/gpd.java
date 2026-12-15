package defpackage;

import java.util.Arrays;
public abstract class gpd {
    public static ix4[] a(ix4[] ix4VarArr, ix4[] ix4VarArr2, long[] jArr) {
        ix4[] ix4VarArr3 = (ix4[]) ix4VarArr2.clone();
        Arrays.sort(ix4VarArr3, new v23((byte) 22));
        long[] jArr2 = new long[ix4VarArr3.length];
        for (int i = 0; i < ix4VarArr3.length; i++) {
            jArr2[i] = ix4VarArr3[i].b();
        }
        ix4[] ix4VarArr4 = new ix4[ix4VarArr.length];
        int i2 = 0;
        boolean z = false;
        for (ix4 ix4Var : ix4VarArr) {
            long b = ix4Var.b();
            int binarySearch = Arrays.binarySearch(jArr2, b);
            if (binarySearch >= 0) {
                if (ix4Var.c(ix4VarArr3[binarySearch])) {
                    ix4VarArr3[binarySearch] = ix4Var;
                }
                z = true;
            } else {
                if (Arrays.binarySearch(jArr, b) >= 0) {
                    ix4VarArr4[i2] = ix4Var;
                    i2++;
                }
                z = true;
            }
        }
        ix4[] ix4VarArr5 = new ix4[ix4VarArr3.length];
        int i3 = 0;
        for (ix4 ix4Var2 : ix4VarArr3) {
            if (Arrays.binarySearch(jArr, ix4Var2.b()) >= 0) {
                ix4VarArr5[i3] = ix4Var2;
                i3++;
            }
        }
        v23 v23Var = ix4.k;
        Arrays.sort(ix4VarArr5, 0, i3, v23Var);
        if (!z) {
            for (int i4 = 0; i4 < i3; i4++) {
                ix4 ix4Var3 = ix4VarArr5[i4];
                int binarySearch2 = Arrays.binarySearch(ix4VarArr, ix4Var3, v23Var);
                if (binarySearch2 >= 0 && ix4VarArr[binarySearch2] == ix4Var3) {
                }
            }
            return ix4VarArr;
        }
        return jy4.e(ix4VarArr4, i2, ix4VarArr5, 0, i3);
    }
}

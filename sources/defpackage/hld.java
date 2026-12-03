package defpackage;

import java.util.Arrays;
public abstract class hld {
    public static dw4[] a(dw4[] dw4VarArr, dw4[] dw4VarArr2, long[] jArr) {
        dw4[] dw4VarArr3 = (dw4[]) dw4VarArr2.clone();
        Arrays.sort(dw4VarArr3, new b23((byte) 22));
        long[] jArr2 = new long[dw4VarArr3.length];
        for (int i = 0; i < dw4VarArr3.length; i++) {
            jArr2[i] = dw4VarArr3[i].b();
        }
        dw4[] dw4VarArr4 = new dw4[dw4VarArr.length];
        int i2 = 0;
        boolean z = false;
        for (dw4 dw4Var : dw4VarArr) {
            long b = dw4Var.b();
            int binarySearch = Arrays.binarySearch(jArr2, b);
            if (binarySearch >= 0) {
                if (dw4Var.c(dw4VarArr3[binarySearch])) {
                    dw4VarArr3[binarySearch] = dw4Var;
                }
                z = true;
            } else {
                if (Arrays.binarySearch(jArr, b) >= 0) {
                    dw4VarArr4[i2] = dw4Var;
                    i2++;
                }
                z = true;
            }
        }
        dw4[] dw4VarArr5 = new dw4[dw4VarArr3.length];
        int i3 = 0;
        for (dw4 dw4Var2 : dw4VarArr3) {
            if (Arrays.binarySearch(jArr, dw4Var2.b()) >= 0) {
                dw4VarArr5[i3] = dw4Var2;
                i3++;
            }
        }
        b23 b23Var = dw4.k;
        Arrays.sort(dw4VarArr5, 0, i3, b23Var);
        if (!z) {
            for (int i4 = 0; i4 < i3; i4++) {
                dw4 dw4Var3 = dw4VarArr5[i4];
                int binarySearch2 = Arrays.binarySearch(dw4VarArr, dw4Var3, b23Var);
                if (binarySearch2 >= 0 && dw4VarArr[binarySearch2] == dw4Var3) {
                }
            }
            return dw4VarArr;
        }
        return dx4.e(dw4VarArr4, i2, dw4VarArr5, 0, i3);
    }
}

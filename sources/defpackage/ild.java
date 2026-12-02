package defpackage;

import java.util.Arrays;
public abstract class ild {
    public static ew4[] a(ew4[] ew4VarArr, ew4[] ew4VarArr2, long[] jArr) {
        ew4[] ew4VarArr3 = (ew4[]) ew4VarArr2.clone();
        Arrays.sort(ew4VarArr3, new b23((byte) 22));
        long[] jArr2 = new long[ew4VarArr3.length];
        for (int i = 0; i < ew4VarArr3.length; i++) {
            jArr2[i] = ew4VarArr3[i].b();
        }
        ew4[] ew4VarArr4 = new ew4[ew4VarArr.length];
        int i2 = 0;
        boolean z = false;
        for (ew4 ew4Var : ew4VarArr) {
            long b = ew4Var.b();
            int binarySearch = Arrays.binarySearch(jArr2, b);
            if (binarySearch >= 0) {
                if (ew4Var.c(ew4VarArr3[binarySearch])) {
                    ew4VarArr3[binarySearch] = ew4Var;
                }
                z = true;
            } else {
                if (Arrays.binarySearch(jArr, b) >= 0) {
                    ew4VarArr4[i2] = ew4Var;
                    i2++;
                }
                z = true;
            }
        }
        ew4[] ew4VarArr5 = new ew4[ew4VarArr3.length];
        int i3 = 0;
        for (ew4 ew4Var2 : ew4VarArr3) {
            if (Arrays.binarySearch(jArr, ew4Var2.b()) >= 0) {
                ew4VarArr5[i3] = ew4Var2;
                i3++;
            }
        }
        b23 b23Var = ew4.k;
        Arrays.sort(ew4VarArr5, 0, i3, b23Var);
        if (!z) {
            for (int i4 = 0; i4 < i3; i4++) {
                ew4 ew4Var3 = ew4VarArr5[i4];
                int binarySearch2 = Arrays.binarySearch(ew4VarArr, ew4Var3, b23Var);
                if (binarySearch2 >= 0 && ew4VarArr[binarySearch2] == ew4Var3) {
                }
            }
            return ew4VarArr;
        }
        return ex4.e(ew4VarArr4, i2, ew4VarArr5, 0, i3);
    }
}

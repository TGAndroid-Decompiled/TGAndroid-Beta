package defpackage;

import java.util.Arrays;
public abstract class gcg {
    public static oy4[] a(oy4[] oy4VarArr, oy4[] oy4VarArr2, long[] jArr) {
        oy4[] oy4VarArr3 = (oy4[]) oy4VarArr2.clone();
        Arrays.sort(oy4VarArr3, new a23((byte) 23));
        long[] jArr2 = new long[oy4VarArr3.length];
        for (int i = 0; i < oy4VarArr3.length; i++) {
            jArr2[i] = oy4VarArr3[i].b();
        }
        oy4[] oy4VarArr4 = new oy4[oy4VarArr.length];
        int i2 = 0;
        boolean z = false;
        for (oy4 oy4Var : oy4VarArr) {
            long b = oy4Var.b();
            int binarySearch = Arrays.binarySearch(jArr2, b);
            if (binarySearch >= 0) {
                if (oy4Var.c(oy4VarArr3[binarySearch])) {
                    oy4VarArr3[binarySearch] = oy4Var;
                }
                z = true;
            } else {
                if (Arrays.binarySearch(jArr, b) >= 0) {
                    oy4VarArr4[i2] = oy4Var;
                    i2++;
                }
                z = true;
            }
        }
        oy4[] oy4VarArr5 = new oy4[oy4VarArr3.length];
        int i3 = 0;
        for (oy4 oy4Var2 : oy4VarArr3) {
            if (Arrays.binarySearch(jArr, oy4Var2.b()) >= 0) {
                oy4VarArr5[i3] = oy4Var2;
                i3++;
            }
        }
        a23 a23Var = oy4.k;
        Arrays.sort(oy4VarArr5, 0, i3, a23Var);
        if (!z) {
            for (int i4 = 0; i4 < i3; i4++) {
                oy4 oy4Var3 = oy4VarArr5[i4];
                int binarySearch2 = Arrays.binarySearch(oy4VarArr, oy4Var3, a23Var);
                if (binarySearch2 >= 0 && oy4VarArr[binarySearch2] == oy4Var3) {
                }
            }
            return oy4VarArr;
        }
        return nz4.e(oy4VarArr4, i2, oy4VarArr5, 0, i3);
    }
}

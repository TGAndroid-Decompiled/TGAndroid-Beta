package defpackage;

import java.util.Arrays;
public abstract class cnd {
    public static sw4[] a(sw4[] sw4VarArr, sw4[] sw4VarArr2, long[] jArr) {
        sw4[] sw4VarArr3 = (sw4[]) sw4VarArr2.clone();
        Arrays.sort(sw4VarArr3, new g23((byte) 22));
        long[] jArr2 = new long[sw4VarArr3.length];
        for (int i = 0; i < sw4VarArr3.length; i++) {
            jArr2[i] = sw4VarArr3[i].b();
        }
        sw4[] sw4VarArr4 = new sw4[sw4VarArr.length];
        int i2 = 0;
        boolean z = false;
        for (sw4 sw4Var : sw4VarArr) {
            long b = sw4Var.b();
            int binarySearch = Arrays.binarySearch(jArr2, b);
            if (binarySearch >= 0) {
                if (sw4Var.c(sw4VarArr3[binarySearch])) {
                    sw4VarArr3[binarySearch] = sw4Var;
                }
                z = true;
            } else {
                if (Arrays.binarySearch(jArr, b) >= 0) {
                    sw4VarArr4[i2] = sw4Var;
                    i2++;
                }
                z = true;
            }
        }
        sw4[] sw4VarArr5 = new sw4[sw4VarArr3.length];
        int i3 = 0;
        for (sw4 sw4Var2 : sw4VarArr3) {
            if (Arrays.binarySearch(jArr, sw4Var2.b()) >= 0) {
                sw4VarArr5[i3] = sw4Var2;
                i3++;
            }
        }
        g23 g23Var = sw4.k;
        Arrays.sort(sw4VarArr5, 0, i3, g23Var);
        if (!z) {
            for (int i4 = 0; i4 < i3; i4++) {
                sw4 sw4Var3 = sw4VarArr5[i4];
                int binarySearch2 = Arrays.binarySearch(sw4VarArr, sw4Var3, g23Var);
                if (binarySearch2 >= 0 && sw4VarArr[binarySearch2] == sw4Var3) {
                }
            }
            return sw4VarArr;
        }
        return tx4.e(sw4VarArr4, i2, sw4VarArr5, 0, i3);
    }
}

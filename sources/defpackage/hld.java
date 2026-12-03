package defpackage;

import java.util.Arrays;
public abstract class hld {
    public static fw4[] a(fw4[] fw4VarArr, fw4[] fw4VarArr2, long[] jArr) {
        fw4[] fw4VarArr3 = (fw4[]) fw4VarArr2.clone();
        Arrays.sort(fw4VarArr3, new c23((byte) 22));
        long[] jArr2 = new long[fw4VarArr3.length];
        for (int i = 0; i < fw4VarArr3.length; i++) {
            jArr2[i] = fw4VarArr3[i].b();
        }
        fw4[] fw4VarArr4 = new fw4[fw4VarArr.length];
        int i2 = 0;
        boolean z = false;
        for (fw4 fw4Var : fw4VarArr) {
            long b = fw4Var.b();
            int binarySearch = Arrays.binarySearch(jArr2, b);
            if (binarySearch >= 0) {
                if (fw4Var.c(fw4VarArr3[binarySearch])) {
                    fw4VarArr3[binarySearch] = fw4Var;
                }
                z = true;
            } else {
                if (Arrays.binarySearch(jArr, b) >= 0) {
                    fw4VarArr4[i2] = fw4Var;
                    i2++;
                }
                z = true;
            }
        }
        fw4[] fw4VarArr5 = new fw4[fw4VarArr3.length];
        int i3 = 0;
        for (fw4 fw4Var2 : fw4VarArr3) {
            if (Arrays.binarySearch(jArr, fw4Var2.b()) >= 0) {
                fw4VarArr5[i3] = fw4Var2;
                i3++;
            }
        }
        c23 c23Var = fw4.k;
        Arrays.sort(fw4VarArr5, 0, i3, c23Var);
        if (!z) {
            for (int i4 = 0; i4 < i3; i4++) {
                fw4 fw4Var3 = fw4VarArr5[i4];
                int binarySearch2 = Arrays.binarySearch(fw4VarArr, fw4Var3, c23Var);
                if (binarySearch2 >= 0 && fw4VarArr[binarySearch2] == fw4Var3) {
                }
            }
            return fw4VarArr;
        }
        return fx4.e(fw4VarArr4, i2, fw4VarArr5, 0, i3);
    }
}

package defpackage;

import java.util.Arrays;
public abstract class h1e {
    public static s25[] a(s25[] s25VarArr, s25[] s25VarArr2, long[] jArr) {
        s25[] s25VarArr3 = (s25[]) s25VarArr2.clone();
        Arrays.sort(s25VarArr3, new b53((byte) 22));
        long[] jArr2 = new long[s25VarArr3.length];
        for (int i = 0; i < s25VarArr3.length; i++) {
            jArr2[i] = s25VarArr3[i].b();
        }
        s25[] s25VarArr4 = new s25[s25VarArr.length];
        int i2 = 0;
        boolean z = false;
        for (s25 s25Var : s25VarArr) {
            long b = s25Var.b();
            int binarySearch = Arrays.binarySearch(jArr2, b);
            if (binarySearch >= 0) {
                if (s25Var.c(s25VarArr3[binarySearch])) {
                    s25VarArr3[binarySearch] = s25Var;
                }
                z = true;
            } else {
                if (Arrays.binarySearch(jArr, b) >= 0) {
                    s25VarArr4[i2] = s25Var;
                    i2++;
                }
                z = true;
            }
        }
        s25[] s25VarArr5 = new s25[s25VarArr3.length];
        int i3 = 0;
        for (s25 s25Var2 : s25VarArr3) {
            if (Arrays.binarySearch(jArr, s25Var2.b()) >= 0) {
                s25VarArr5[i3] = s25Var2;
                i3++;
            }
        }
        b53 b53Var = s25.k;
        Arrays.sort(s25VarArr5, 0, i3, b53Var);
        if (!z) {
            for (int i4 = 0; i4 < i3; i4++) {
                s25 s25Var3 = s25VarArr5[i4];
                int binarySearch2 = Arrays.binarySearch(s25VarArr, s25Var3, b53Var);
                if (binarySearch2 >= 0 && s25VarArr[binarySearch2] == s25Var3) {
                }
            }
            return s25VarArr;
        }
        return r35.e(s25VarArr4, i2, s25VarArr5, 0, i3);
    }
}

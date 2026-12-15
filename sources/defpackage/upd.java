package defpackage;

import java.util.Arrays;
public abstract class upd {
    public static nx4[] a(nx4[] nx4VarArr, nx4[] nx4VarArr2, long[] jArr) {
        nx4[] nx4VarArr3 = (nx4[]) nx4VarArr2.clone();
        Arrays.sort(nx4VarArr3, new v23((byte) 22));
        long[] jArr2 = new long[nx4VarArr3.length];
        for (int i = 0; i < nx4VarArr3.length; i++) {
            jArr2[i] = nx4VarArr3[i].b();
        }
        nx4[] nx4VarArr4 = new nx4[nx4VarArr.length];
        int i2 = 0;
        boolean z = false;
        for (nx4 nx4Var : nx4VarArr) {
            long b = nx4Var.b();
            int binarySearch = Arrays.binarySearch(jArr2, b);
            if (binarySearch >= 0) {
                if (nx4Var.c(nx4VarArr3[binarySearch])) {
                    nx4VarArr3[binarySearch] = nx4Var;
                }
                z = true;
            } else {
                if (Arrays.binarySearch(jArr, b) >= 0) {
                    nx4VarArr4[i2] = nx4Var;
                    i2++;
                }
                z = true;
            }
        }
        nx4[] nx4VarArr5 = new nx4[nx4VarArr3.length];
        int i3 = 0;
        for (nx4 nx4Var2 : nx4VarArr3) {
            if (Arrays.binarySearch(jArr, nx4Var2.b()) >= 0) {
                nx4VarArr5[i3] = nx4Var2;
                i3++;
            }
        }
        v23 v23Var = nx4.k;
        Arrays.sort(nx4VarArr5, 0, i3, v23Var);
        if (!z) {
            for (int i4 = 0; i4 < i3; i4++) {
                nx4 nx4Var3 = nx4VarArr5[i4];
                int binarySearch2 = Arrays.binarySearch(nx4VarArr, nx4Var3, v23Var);
                if (binarySearch2 >= 0 && nx4VarArr[binarySearch2] == nx4Var3) {
                }
            }
            return nx4VarArr;
        }
        return oy4.e(nx4VarArr4, i2, nx4VarArr5, 0, i3);
    }
}

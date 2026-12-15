package defpackage;

import java.util.Arrays;
public abstract class qpd {
    public static kx4[] a(kx4[] kx4VarArr, kx4[] kx4VarArr2, long[] jArr) {
        kx4[] kx4VarArr3 = (kx4[]) kx4VarArr2.clone();
        Arrays.sort(kx4VarArr3, new v23((byte) 22));
        long[] jArr2 = new long[kx4VarArr3.length];
        for (int i = 0; i < kx4VarArr3.length; i++) {
            jArr2[i] = kx4VarArr3[i].b();
        }
        kx4[] kx4VarArr4 = new kx4[kx4VarArr.length];
        int i2 = 0;
        boolean z = false;
        for (kx4 kx4Var : kx4VarArr) {
            long b = kx4Var.b();
            int binarySearch = Arrays.binarySearch(jArr2, b);
            if (binarySearch >= 0) {
                if (kx4Var.c(kx4VarArr3[binarySearch])) {
                    kx4VarArr3[binarySearch] = kx4Var;
                }
                z = true;
            } else {
                if (Arrays.binarySearch(jArr, b) >= 0) {
                    kx4VarArr4[i2] = kx4Var;
                    i2++;
                }
                z = true;
            }
        }
        kx4[] kx4VarArr5 = new kx4[kx4VarArr3.length];
        int i3 = 0;
        for (kx4 kx4Var2 : kx4VarArr3) {
            if (Arrays.binarySearch(jArr, kx4Var2.b()) >= 0) {
                kx4VarArr5[i3] = kx4Var2;
                i3++;
            }
        }
        v23 v23Var = kx4.k;
        Arrays.sort(kx4VarArr5, 0, i3, v23Var);
        if (!z) {
            for (int i4 = 0; i4 < i3; i4++) {
                kx4 kx4Var3 = kx4VarArr5[i4];
                int binarySearch2 = Arrays.binarySearch(kx4VarArr, kx4Var3, v23Var);
                if (binarySearch2 >= 0 && kx4VarArr[binarySearch2] == kx4Var3) {
                }
            }
            return kx4VarArr;
        }
        return ly4.e(kx4VarArr4, i2, kx4VarArr5, 0, i3);
    }
}

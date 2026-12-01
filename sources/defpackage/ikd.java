package defpackage;

import java.util.Arrays;
public abstract class ikd {
    public static kv4[] a(kv4[] kv4VarArr, kv4[] kv4VarArr2, long[] jArr) {
        kv4[] kv4VarArr3 = (kv4[]) kv4VarArr2.clone();
        Arrays.sort(kv4VarArr3, new i13((byte) 22));
        long[] jArr2 = new long[kv4VarArr3.length];
        for (int i = 0; i < kv4VarArr3.length; i++) {
            jArr2[i] = kv4VarArr3[i].b();
        }
        kv4[] kv4VarArr4 = new kv4[kv4VarArr.length];
        int i2 = 0;
        boolean z = false;
        for (kv4 kv4Var : kv4VarArr) {
            long b = kv4Var.b();
            int binarySearch = Arrays.binarySearch(jArr2, b);
            if (binarySearch >= 0) {
                if (kv4Var.c(kv4VarArr3[binarySearch])) {
                    kv4VarArr3[binarySearch] = kv4Var;
                }
                z = true;
            } else {
                if (Arrays.binarySearch(jArr, b) >= 0) {
                    kv4VarArr4[i2] = kv4Var;
                    i2++;
                }
                z = true;
            }
        }
        kv4[] kv4VarArr5 = new kv4[kv4VarArr3.length];
        int i3 = 0;
        for (kv4 kv4Var2 : kv4VarArr3) {
            if (Arrays.binarySearch(jArr, kv4Var2.b()) >= 0) {
                kv4VarArr5[i3] = kv4Var2;
                i3++;
            }
        }
        i13 i13Var = kv4.k;
        Arrays.sort(kv4VarArr5, 0, i3, i13Var);
        if (!z) {
            for (int i4 = 0; i4 < i3; i4++) {
                kv4 kv4Var3 = kv4VarArr5[i4];
                int binarySearch2 = Arrays.binarySearch(kv4VarArr, kv4Var3, i13Var);
                if (binarySearch2 >= 0 && kv4VarArr[binarySearch2] == kv4Var3) {
                }
            }
            return kv4VarArr;
        }
        return jw4.e(kv4VarArr4, i2, kv4VarArr5, 0, i3);
    }
}

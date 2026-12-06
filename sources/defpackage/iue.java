package defpackage;

import java.util.Arrays;
public abstract class iue {
    public static rk7 a(hd3 hd3Var, boolean z, boolean z2) {
        ka5 ka5Var;
        if (!z) {
            ka5Var = fq5.b;
        } else if (z2) {
            ka5Var = fq5.c;
        } else {
            ka5Var = null;
        }
        rk7 Z = new pm4((byte) 7).Z(hd3Var, ka5Var, 0);
        if (Z == null || Z.a.length == 0) {
            return null;
        }
        return Z;
    }

    public static e27 b(r48 r48Var) {
        r48Var.O(1);
        int D = r48Var.D();
        long j = r48Var.b + D;
        int i = D / 18;
        long[] jArr = new long[i];
        long[] jArr2 = new long[i];
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                break;
            }
            long u = r48Var.u();
            if (u == -1) {
                jArr = Arrays.copyOf(jArr, i2);
                jArr2 = Arrays.copyOf(jArr2, i2);
                break;
            }
            jArr[i2] = u;
            jArr2[i2] = r48Var.u();
            r48Var.O(2);
            i2++;
        }
        r48Var.O((int) (j - r48Var.b));
        return new e27(jArr, jArr2, false, (byte) 27);
    }
}

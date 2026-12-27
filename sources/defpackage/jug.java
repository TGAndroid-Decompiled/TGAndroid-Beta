package defpackage;

import java.util.Arrays;
public abstract class jug {
    public static mt7 a(pg3 pg3Var, boolean z, boolean z2) {
        ye5 ye5Var;
        if (!z) {
            ye5Var = yx5.b;
        } else if (z2) {
            ye5Var = yx5.c;
        } else {
            ye5Var = null;
        }
        mt7 T = new bl3((byte) 12).T(pg3Var, ye5Var, 0);
        if (T == null || T.a.length == 0) {
            return null;
        }
        return T;
    }

    public static us4 b(te8 te8Var) {
        te8Var.O(1);
        int D = te8Var.D();
        long j = te8Var.b + D;
        int i = D / 18;
        long[] jArr = new long[i];
        long[] jArr2 = new long[i];
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                break;
            }
            long u = te8Var.u();
            if (u == -1) {
                jArr = Arrays.copyOf(jArr, i2);
                jArr2 = Arrays.copyOf(jArr2, i2);
                break;
            }
            jArr[i2] = u;
            jArr2[i2] = te8Var.u();
            te8Var.O(2);
            i2++;
        }
        te8Var.O((int) (j - te8Var.b));
        return new us4(jArr, jArr2, (byte) 0);
    }
}

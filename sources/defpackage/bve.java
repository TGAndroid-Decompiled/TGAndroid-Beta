package defpackage;

import java.util.Arrays;
public abstract class bve {
    public static xl7 a(md3 md3Var, boolean z, boolean z2) {
        pb5 pb5Var;
        if (!z) {
            pb5Var = jr5.b;
        } else if (z2) {
            pb5Var = jr5.c;
        } else {
            pb5Var = null;
        }
        xl7 e0 = new cv4((byte) 6).e0(md3Var, pb5Var, 0);
        if (e0 == null || e0.a.length == 0) {
            return null;
        }
        return e0;
    }

    public static i37 b(z58 z58Var) {
        z58Var.O(1);
        int D = z58Var.D();
        long j = z58Var.b + D;
        int i = D / 18;
        long[] jArr = new long[i];
        long[] jArr2 = new long[i];
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                break;
            }
            long u = z58Var.u();
            if (u == -1) {
                jArr = Arrays.copyOf(jArr, i2);
                jArr2 = Arrays.copyOf(jArr2, i2);
                break;
            }
            jArr[i2] = u;
            jArr2[i2] = z58Var.u();
            z58Var.O(2);
            i2++;
        }
        z58Var.O((int) (j - z58Var.b));
        return new i37(jArr, jArr2, false, (byte) 27);
    }
}

package defpackage;

import java.util.Arrays;
public abstract class cbf {
    public static qt7 a(xg3 xg3Var, boolean z, boolean z2) {
        ff5 ff5Var;
        if (!z) {
            ff5Var = hy5.b;
        } else if (z2) {
            ff5Var = hy5.c;
        } else {
            ff5Var = null;
        }
        qt7 P0 = new ei3((byte) 14).P0(xg3Var, ff5Var, 0);
        if (P0 == null || P0.a.length == 0) {
            return null;
        }
        return P0;
    }

    public static ct4 b(ye8 ye8Var) {
        ye8Var.O(1);
        int D = ye8Var.D();
        long j = ye8Var.b + D;
        int i = D / 18;
        long[] jArr = new long[i];
        long[] jArr2 = new long[i];
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                break;
            }
            long u = ye8Var.u();
            if (u == -1) {
                jArr = Arrays.copyOf(jArr, i2);
                jArr2 = Arrays.copyOf(jArr2, i2);
                break;
            }
            jArr[i2] = u;
            jArr2[i2] = ye8Var.u();
            ye8Var.O(2);
            i2++;
        }
        ye8Var.O((int) (j - ye8Var.b));
        return new ct4(jArr, jArr2, (byte) 0);
    }
}

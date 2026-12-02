package defpackage;

import java.util.Arrays;
public abstract class ose {
    public static ak7 a(bd3 bd3Var, boolean z, boolean z2) {
        v95 v95Var;
        if (!z) {
            v95Var = qp5.b;
        } else if (z2) {
            v95Var = qp5.c;
        } else {
            v95Var = null;
        }
        ak7 e0 = new zo3((byte) 10).e0(bd3Var, v95Var, 0);
        if (e0 == null || e0.a.length == 0) {
            return null;
        }
        return e0;
    }

    public static n17 b(d38 d38Var) {
        d38Var.O(1);
        int D = d38Var.D();
        long j = d38Var.b + D;
        int i = D / 18;
        long[] jArr = new long[i];
        long[] jArr2 = new long[i];
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                break;
            }
            long u = d38Var.u();
            if (u == -1) {
                jArr = Arrays.copyOf(jArr, i2);
                jArr2 = Arrays.copyOf(jArr2, i2);
                break;
            }
            jArr[i2] = u;
            jArr2[i2] = d38Var.u();
            d38Var.O(2);
            i2++;
        }
        d38Var.O((int) (j - d38Var.b));
        return new n17(jArr, jArr2, false, (byte) 28);
    }
}

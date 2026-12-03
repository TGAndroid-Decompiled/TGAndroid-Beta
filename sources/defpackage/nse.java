package defpackage;

import java.util.Arrays;
public abstract class nse {
    public static zj7 a(bd3 bd3Var, boolean z, boolean z2) {
        u95 u95Var;
        if (!z) {
            u95Var = pp5.b;
        } else if (z2) {
            u95Var = pp5.c;
        } else {
            u95Var = null;
        }
        zj7 e0 = new zo3((byte) 10).e0(bd3Var, u95Var, 0);
        if (e0 == null || e0.a.length == 0) {
            return null;
        }
        return e0;
    }

    public static m17 b(c38 c38Var) {
        c38Var.O(1);
        int D = c38Var.D();
        long j = c38Var.b + D;
        int i = D / 18;
        long[] jArr = new long[i];
        long[] jArr2 = new long[i];
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                break;
            }
            long u = c38Var.u();
            if (u == -1) {
                jArr = Arrays.copyOf(jArr, i2);
                jArr2 = Arrays.copyOf(jArr2, i2);
                break;
            }
            jArr[i2] = u;
            jArr2[i2] = c38Var.u();
            c38Var.O(2);
            i2++;
        }
        c38Var.O((int) (j - c38Var.b));
        return new m17(jArr, jArr2, false, (byte) 28);
    }
}

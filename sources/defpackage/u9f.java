package defpackage;

import java.util.Arrays;
public abstract class u9f {
    public static ct7 a(vg3 vg3Var, boolean z, boolean z2) {
        bf5 bf5Var;
        if (!z) {
            bf5Var = dy5.b;
        } else if (z2) {
            bf5Var = dy5.c;
        } else {
            bf5Var = null;
        }
        ct7 P0 = new ci3((byte) 14).P0(vg3Var, bf5Var, 0);
        if (P0 == null || P0.a.length == 0) {
            return null;
        }
        return P0;
    }

    public static at4 b(yd8 yd8Var) {
        yd8Var.O(1);
        int D = yd8Var.D();
        long j = yd8Var.b + D;
        int i = D / 18;
        long[] jArr = new long[i];
        long[] jArr2 = new long[i];
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                break;
            }
            long u = yd8Var.u();
            if (u == -1) {
                jArr = Arrays.copyOf(jArr, i2);
                jArr2 = Arrays.copyOf(jArr2, i2);
                break;
            }
            jArr[i2] = u;
            jArr2[i2] = yd8Var.u();
            yd8Var.O(2);
            i2++;
        }
        yd8Var.O((int) (j - yd8Var.b));
        return new at4(jArr, jArr2, (byte) 0);
    }
}

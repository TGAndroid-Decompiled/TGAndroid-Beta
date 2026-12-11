package defpackage;

import java.util.Arrays;
public abstract class tue {
    public static kl7 a(kd3 kd3Var, boolean z, boolean z2) {
        pb5 pb5Var;
        if (!z) {
            pb5Var = ir5.b;
        } else if (z2) {
            pb5Var = ir5.c;
        } else {
            pb5Var = null;
        }
        kl7 Y = new av4((byte) 6).Y(kd3Var, pb5Var, 0);
        if (Y == null || Y.a.length == 0) {
            return null;
        }
        return Y;
    }

    public static w27 b(o58 o58Var) {
        o58Var.O(1);
        int D = o58Var.D();
        long j = o58Var.b + D;
        int i = D / 18;
        long[] jArr = new long[i];
        long[] jArr2 = new long[i];
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                break;
            }
            long u = o58Var.u();
            if (u == -1) {
                jArr = Arrays.copyOf(jArr, i2);
                jArr2 = Arrays.copyOf(jArr2, i2);
                break;
            }
            jArr[i2] = u;
            jArr2[i2] = o58Var.u();
            o58Var.O(2);
            i2++;
        }
        o58Var.O((int) (j - o58Var.b));
        return new w27(jArr, jArr2, false, (byte) 27);
    }
}

package defpackage;

import java.util.Arrays;
public abstract class voh {
    public static on7 a(td3 td3Var, boolean z, boolean z2) {
        wa5 wa5Var;
        if (!z) {
            wa5Var = ls5.b;
        } else if (z2) {
            wa5Var = ls5.c;
        } else {
            wa5Var = null;
        }
        on7 u = new cf3((byte) 13).u(td3Var, wa5Var, 0);
        if (u == null || u.a.length == 0) {
            return null;
        }
        return u;
    }

    public static kf4 b(r88 r88Var) {
        r88Var.O(1);
        int D = r88Var.D();
        long j = r88Var.b + D;
        int i = D / 18;
        long[] jArr = new long[i];
        long[] jArr2 = new long[i];
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                break;
            }
            long u = r88Var.u();
            if (u == -1) {
                jArr = Arrays.copyOf(jArr, i2);
                jArr2 = Arrays.copyOf(jArr2, i2);
                break;
            }
            jArr[i2] = u;
            jArr2[i2] = r88Var.u();
            r88Var.O(2);
            i2++;
        }
        r88Var.O((int) (j - r88Var.b));
        return new kf4(jArr, jArr2, (byte) 2);
    }
}

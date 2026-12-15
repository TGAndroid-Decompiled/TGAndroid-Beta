package defpackage;

import java.util.Arrays;
public abstract class exe {
    public static nm7 a(yd3 yd3Var, boolean z, boolean z2) {
        j95 j95Var;
        if (!z) {
            j95Var = is5.b;
        } else if (z2) {
            j95Var = is5.c;
        } else {
            j95Var = null;
        }
        nm7 p0 = new w64((byte) 10).p0(yd3Var, j95Var, 0);
        if (p0 == null || p0.a.length == 0) {
            return null;
        }
        return p0;
    }

    public static x37 b(v68 v68Var) {
        v68Var.O(1);
        int D = v68Var.D();
        long j = v68Var.b + D;
        int i = D / 18;
        long[] jArr = new long[i];
        long[] jArr2 = new long[i];
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                break;
            }
            long u = v68Var.u();
            if (u == -1) {
                jArr = Arrays.copyOf(jArr, i2);
                jArr2 = Arrays.copyOf(jArr2, i2);
                break;
            }
            jArr[i2] = u;
            jArr2[i2] = v68Var.u();
            v68Var.O(2);
            i2++;
        }
        v68Var.O((int) (j - v68Var.b));
        return new x37(jArr, jArr2, false, (byte) 27);
    }
}

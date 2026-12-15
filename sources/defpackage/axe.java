package defpackage;

import java.util.Arrays;
public abstract class axe {
    public static km7 a(yd3 yd3Var, boolean z, boolean z2) {
        g95 g95Var;
        if (!z) {
            g95Var = fs5.b;
        } else if (z2) {
            g95Var = fs5.c;
        } else {
            g95Var = null;
        }
        km7 p0 = new v64((byte) 10).p0(yd3Var, g95Var, 0);
        if (p0 == null || p0.a.length == 0) {
            return null;
        }
        return p0;
    }

    public static u37 b(s68 s68Var) {
        s68Var.O(1);
        int D = s68Var.D();
        long j = s68Var.b + D;
        int i = D / 18;
        long[] jArr = new long[i];
        long[] jArr2 = new long[i];
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                break;
            }
            long u = s68Var.u();
            if (u == -1) {
                jArr = Arrays.copyOf(jArr, i2);
                jArr2 = Arrays.copyOf(jArr2, i2);
                break;
            }
            jArr[i2] = u;
            jArr2[i2] = s68Var.u();
            s68Var.O(2);
            i2++;
        }
        s68Var.O((int) (j - s68Var.b));
        return new u37(jArr, jArr2, false, (byte) 27);
    }
}

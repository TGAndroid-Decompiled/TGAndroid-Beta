package defpackage;

import java.util.Arrays;
public abstract class ioe {
    public static ch7 a(lb3 lb3Var, boolean z, boolean z2) {
        uj4 uj4Var;
        if (!z) {
            uj4Var = um5.b;
        } else if (z2) {
            uj4Var = um5.c;
        } else {
            uj4Var = null;
        }
        ch7 c0 = new jj3((byte) 12).c0(lb3Var, uj4Var, 0);
        if (c0 == null || c0.a.length == 0) {
            return null;
        }
        return c0;
    }

    public static th2 b(b08 b08Var) {
        b08Var.O(1);
        int D = b08Var.D();
        long j = b08Var.b + D;
        int i = D / 18;
        long[] jArr = new long[i];
        long[] jArr2 = new long[i];
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                break;
            }
            long u = b08Var.u();
            if (u == -1) {
                jArr = Arrays.copyOf(jArr, i2);
                jArr2 = Arrays.copyOf(jArr2, i2);
                break;
            }
            jArr[i2] = u;
            jArr2[i2] = b08Var.u();
            b08Var.O(2);
            i2++;
        }
        b08Var.O((int) (j - b08Var.b));
        return new th2(jArr, jArr2, (byte) 29);
    }
}

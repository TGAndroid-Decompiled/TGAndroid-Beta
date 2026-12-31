package defpackage;

import java.util.Arrays;
public abstract class fxh {
    public static ij7 a(ec3 ec3Var, boolean z, boolean z2) {
        c85 c85Var;
        if (!z) {
            c85Var = ep5.b;
        } else if (z2) {
            c85Var = ep5.c;
        } else {
            c85Var = null;
        }
        ij7 E0 = new lh3((byte) 12).E0(ec3Var, c85Var, 0);
        if (E0 == null || E0.a.length == 0) {
            return null;
        }
        return E0;
    }

    public static nw3 b(h48 h48Var) {
        h48Var.O(1);
        int D = h48Var.D();
        long j = h48Var.b + D;
        int i = D / 18;
        long[] jArr = new long[i];
        long[] jArr2 = new long[i];
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                break;
            }
            long u = h48Var.u();
            if (u == -1) {
                jArr = Arrays.copyOf(jArr, i2);
                jArr2 = Arrays.copyOf(jArr2, i2);
                break;
            }
            jArr[i2] = u;
            jArr2[i2] = h48Var.u();
            h48Var.O(2);
            i2++;
        }
        h48Var.O((int) (j - h48Var.b));
        return new nw3(jArr, jArr2, (byte) 6);
    }
}

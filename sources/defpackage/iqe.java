package defpackage;

import java.util.Arrays;
public abstract class iqe {
    public static fi7 a(ob3 ob3Var, boolean z, boolean z2) {
        d85 d85Var;
        if (!z) {
            d85Var = yn5.b;
        } else if (z2) {
            d85Var = yn5.c;
        } else {
            d85Var = null;
        }
        fi7 U = new h44((byte) 10).U(ob3Var, d85Var, 0);
        if (U == null || U.a.length == 0) {
            return null;
        }
        return U;
    }

    public static uh2 b(i18 i18Var) {
        i18Var.O(1);
        int D = i18Var.D();
        long j = i18Var.b + D;
        int i = D / 18;
        long[] jArr = new long[i];
        long[] jArr2 = new long[i];
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                break;
            }
            long u = i18Var.u();
            if (u == -1) {
                jArr = Arrays.copyOf(jArr, i2);
                jArr2 = Arrays.copyOf(jArr2, i2);
                break;
            }
            jArr[i2] = u;
            jArr2[i2] = i18Var.u();
            i18Var.O(2);
            i2++;
        }
        i18Var.O((int) (j - i18Var.b));
        return new uh2(jArr, jArr2, (byte) 29);
    }
}

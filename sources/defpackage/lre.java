package defpackage;

import java.util.Arrays;
public abstract class lre {
    public static fj7 a(ic3 ic3Var, boolean z, boolean z2) {
        a95 a95Var;
        if (!z) {
            a95Var = vo5.b;
        } else if (z2) {
            a95Var = vo5.c;
        } else {
            a95Var = null;
        }
        fj7 P = new eo3((byte) 11).P(ic3Var, a95Var, 0);
        if (P == null || P.a.length == 0) {
            return null;
        }
        return P;
    }

    public static t07 b(j28 j28Var) {
        j28Var.O(1);
        int D = j28Var.D();
        long j = j28Var.b + D;
        int i = D / 18;
        long[] jArr = new long[i];
        long[] jArr2 = new long[i];
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                break;
            }
            long u = j28Var.u();
            if (u == -1) {
                jArr = Arrays.copyOf(jArr, i2);
                jArr2 = Arrays.copyOf(jArr2, i2);
                break;
            }
            jArr[i2] = u;
            jArr2[i2] = j28Var.u();
            j28Var.O(2);
            i2++;
        }
        j28Var.O((int) (j - j28Var.b));
        return new t07(jArr, jArr2, false, (byte) 28);
    }
}

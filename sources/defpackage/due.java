package defpackage;

import java.util.Arrays;
public abstract class due {
    public static lk7 a(bd3 bd3Var, boolean z, boolean z2) {
        ea5 ea5Var;
        if (!z) {
            ea5Var = yp5.b;
        } else if (z2) {
            ea5Var = yp5.c;
        } else {
            ea5Var = null;
        }
        lk7 S = new ap3((byte) 12).S(bd3Var, ea5Var, 0);
        if (S == null || S.a.length == 0) {
            return null;
        }
        return S;
    }

    public static y17 b(l48 l48Var) {
        l48Var.O(1);
        int D = l48Var.D();
        long j = l48Var.b + D;
        int i = D / 18;
        long[] jArr = new long[i];
        long[] jArr2 = new long[i];
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                break;
            }
            long u = l48Var.u();
            if (u == -1) {
                jArr = Arrays.copyOf(jArr, i2);
                jArr2 = Arrays.copyOf(jArr2, i2);
                break;
            }
            jArr[i2] = u;
            jArr2[i2] = l48Var.u();
            l48Var.O(2);
            i2++;
        }
        l48Var.O((int) (j - l48Var.b));
        return new y17(jArr, jArr2, false, (byte) 28);
    }
}

package defpackage;

import java.util.Comparator;
public final class sf9 implements Comparator {
    public long a;

    @Override
    public final int compare(Object obj, Object obj2) {
        int i;
        int i2;
        int i3;
        int i4;
        tf9 tf9Var = (tf9) obj;
        tf9 tf9Var2 = (tf9) obj2;
        if (this.a >= 0) {
            boolean z = tf9Var.l;
            if (z != tf9Var2.l) {
                if (z) {
                    return -1;
                }
                return 1;
            }
            boolean z2 = tf9Var.P;
            if (z2 != tf9Var2.P) {
                if (z2) {
                    return -1;
                }
                return 1;
            } else if (z2 && (i3 = tf9Var.j) != (i4 = tf9Var2.j)) {
                return i3 - i4;
            } else {
                i = tf9Var.a.lastDrawnPosition;
                i2 = tf9Var2.a.lastDrawnPosition;
            }
        } else {
            boolean z3 = tf9Var.l;
            if (z3 != tf9Var2.l) {
                if (z3) {
                    return -1;
                }
                return 1;
            }
            int i5 = tf9Var.i;
            int i6 = tf9Var2.i;
            if (i5 != i6) {
                return i6 - i5;
            }
            i = tf9Var.a.lastDrawnPosition;
            i2 = tf9Var2.a.lastDrawnPosition;
        }
        return i - i2;
    }
}

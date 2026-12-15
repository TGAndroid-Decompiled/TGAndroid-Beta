package defpackage;

import java.util.Comparator;
public final class rd9 implements Comparator {
    public long a;

    @Override
    public final int compare(Object obj, Object obj2) {
        int i;
        int i2;
        int i3;
        int i4;
        sd9 sd9Var = (sd9) obj;
        sd9 sd9Var2 = (sd9) obj2;
        if (this.a >= 0) {
            boolean z = sd9Var.l;
            if (z != sd9Var2.l) {
                if (z) {
                    return -1;
                }
                return 1;
            }
            boolean z2 = sd9Var.P;
            if (z2 != sd9Var2.P) {
                if (z2) {
                    return -1;
                }
                return 1;
            } else if (z2 && (i3 = sd9Var.j) != (i4 = sd9Var2.j)) {
                return i3 - i4;
            } else {
                i = sd9Var.a.lastDrawnPosition;
                i2 = sd9Var2.a.lastDrawnPosition;
            }
        } else {
            boolean z3 = sd9Var.l;
            if (z3 != sd9Var2.l) {
                if (z3) {
                    return -1;
                }
                return 1;
            }
            int i5 = sd9Var.i;
            int i6 = sd9Var2.i;
            if (i5 != i6) {
                return i6 - i5;
            }
            i = sd9Var.a.lastDrawnPosition;
            i2 = sd9Var2.a.lastDrawnPosition;
        }
        return i - i2;
    }
}

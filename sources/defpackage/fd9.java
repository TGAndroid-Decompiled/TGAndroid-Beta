package defpackage;

import java.util.Comparator;
public final class fd9 implements Comparator {
    public long a;

    @Override
    public final int compare(Object obj, Object obj2) {
        int i;
        int i2;
        int i3;
        int i4;
        gd9 gd9Var = (gd9) obj;
        gd9 gd9Var2 = (gd9) obj2;
        if (this.a >= 0) {
            boolean z = gd9Var.l;
            if (z != gd9Var2.l) {
                if (z) {
                    return -1;
                }
                return 1;
            }
            boolean z2 = gd9Var.P;
            if (z2 != gd9Var2.P) {
                if (z2) {
                    return -1;
                }
                return 1;
            } else if (z2 && (i3 = gd9Var.j) != (i4 = gd9Var2.j)) {
                return i3 - i4;
            } else {
                i = gd9Var.a.lastDrawnPosition;
                i2 = gd9Var2.a.lastDrawnPosition;
            }
        } else {
            boolean z3 = gd9Var.l;
            if (z3 != gd9Var2.l) {
                if (z3) {
                    return -1;
                }
                return 1;
            }
            int i5 = gd9Var.i;
            int i6 = gd9Var2.i;
            if (i5 != i6) {
                return i6 - i5;
            }
            i = gd9Var.a.lastDrawnPosition;
            i2 = gd9Var2.a.lastDrawnPosition;
        }
        return i - i2;
    }
}

package defpackage;

import java.util.Comparator;
public final class kb9 implements Comparator {
    public long a;

    @Override
    public final int compare(Object obj, Object obj2) {
        int i;
        int i2;
        int i3;
        int i4;
        lb9 lb9Var = (lb9) obj;
        lb9 lb9Var2 = (lb9) obj2;
        if (this.a >= 0) {
            boolean z = lb9Var.l;
            if (z != lb9Var2.l) {
                if (z) {
                    return -1;
                }
                return 1;
            }
            boolean z2 = lb9Var.P;
            if (z2 != lb9Var2.P) {
                if (z2) {
                    return -1;
                }
                return 1;
            } else if (z2 && (i3 = lb9Var.j) != (i4 = lb9Var2.j)) {
                return i3 - i4;
            } else {
                i = lb9Var.a.lastDrawnPosition;
                i2 = lb9Var2.a.lastDrawnPosition;
            }
        } else {
            boolean z3 = lb9Var.l;
            if (z3 != lb9Var2.l) {
                if (z3) {
                    return -1;
                }
                return 1;
            }
            int i5 = lb9Var.i;
            int i6 = lb9Var2.i;
            if (i5 != i6) {
                return i6 - i5;
            }
            i = lb9Var.a.lastDrawnPosition;
            i2 = lb9Var2.a.lastDrawnPosition;
        }
        return i - i2;
    }
}

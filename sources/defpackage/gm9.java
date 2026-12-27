package defpackage;

import java.util.Comparator;
public final class gm9 implements Comparator {
    public long a;

    @Override
    public final int compare(Object obj, Object obj2) {
        int i;
        int i2;
        int i3;
        int i4;
        hm9 hm9Var = (hm9) obj;
        hm9 hm9Var2 = (hm9) obj2;
        if (this.a >= 0) {
            boolean z = hm9Var.l;
            if (z != hm9Var2.l) {
                if (z) {
                    return -1;
                }
                return 1;
            }
            boolean z2 = hm9Var.P;
            if (z2 != hm9Var2.P) {
                if (z2) {
                    return -1;
                }
                return 1;
            } else if (z2 && (i3 = hm9Var.j) != (i4 = hm9Var2.j)) {
                return i3 - i4;
            } else {
                i = hm9Var.a.lastDrawnPosition;
                i2 = hm9Var2.a.lastDrawnPosition;
            }
        } else {
            boolean z3 = hm9Var.l;
            if (z3 != hm9Var2.l) {
                if (z3) {
                    return -1;
                }
                return 1;
            }
            int i5 = hm9Var.i;
            int i6 = hm9Var2.i;
            if (i5 != i6) {
                return i6 - i5;
            }
            i = hm9Var.a.lastDrawnPosition;
            i2 = hm9Var2.a.lastDrawnPosition;
        }
        return i - i2;
    }
}

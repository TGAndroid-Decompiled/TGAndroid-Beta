package defpackage;

import java.util.Comparator;
public final class ba9 implements Comparator {
    public long a;

    @Override
    public final int compare(Object obj, Object obj2) {
        int i;
        int i2;
        int i3;
        int i4;
        ca9 ca9Var = (ca9) obj;
        ca9 ca9Var2 = (ca9) obj2;
        if (this.a >= 0) {
            boolean z = ca9Var.l;
            if (z != ca9Var2.l) {
                if (z) {
                    return -1;
                }
                return 1;
            }
            boolean z2 = ca9Var.P;
            if (z2 != ca9Var2.P) {
                if (z2) {
                    return -1;
                }
                return 1;
            } else if (z2 && (i3 = ca9Var.j) != (i4 = ca9Var2.j)) {
                return i3 - i4;
            } else {
                i = ca9Var.a.lastDrawnPosition;
                i2 = ca9Var2.a.lastDrawnPosition;
            }
        } else {
            boolean z3 = ca9Var.l;
            if (z3 != ca9Var2.l) {
                if (z3) {
                    return -1;
                }
                return 1;
            }
            int i5 = ca9Var.i;
            int i6 = ca9Var2.i;
            if (i5 != i6) {
                return i6 - i5;
            }
            i = ca9Var.a.lastDrawnPosition;
            i2 = ca9Var2.a.lastDrawnPosition;
        }
        return i - i2;
    }
}

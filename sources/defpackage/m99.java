package defpackage;

import java.util.Comparator;
public final class m99 implements Comparator {
    public long a;

    @Override
    public final int compare(Object obj, Object obj2) {
        int i;
        int i2;
        int i3;
        int i4;
        n99 n99Var = (n99) obj;
        n99 n99Var2 = (n99) obj2;
        if (this.a >= 0) {
            boolean z = n99Var.l;
            if (z != n99Var2.l) {
                if (z) {
                    return -1;
                }
                return 1;
            }
            boolean z2 = n99Var.P;
            if (z2 != n99Var2.P) {
                if (z2) {
                    return -1;
                }
                return 1;
            } else if (z2 && (i3 = n99Var.j) != (i4 = n99Var2.j)) {
                return i3 - i4;
            } else {
                i = n99Var.a.lastDrawnPosition;
                i2 = n99Var2.a.lastDrawnPosition;
            }
        } else {
            boolean z3 = n99Var.l;
            if (z3 != n99Var2.l) {
                if (z3) {
                    return -1;
                }
                return 1;
            }
            int i5 = n99Var.i;
            int i6 = n99Var2.i;
            if (i5 != i6) {
                return i6 - i5;
            }
            i = n99Var.a.lastDrawnPosition;
            i2 = n99Var2.a.lastDrawnPosition;
        }
        return i - i2;
    }
}

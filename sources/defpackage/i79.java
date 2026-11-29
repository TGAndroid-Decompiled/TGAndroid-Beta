package defpackage;

import java.util.Comparator;
public final class i79 implements Comparator {
    public long a;

    @Override
    public final int compare(Object obj, Object obj2) {
        int i;
        int i2;
        int i3;
        int i4;
        j79 j79Var = (j79) obj;
        j79 j79Var2 = (j79) obj2;
        if (this.a >= 0) {
            boolean z = j79Var.l;
            if (z != j79Var2.l) {
                if (z) {
                    return -1;
                }
                return 1;
            }
            boolean z2 = j79Var.P;
            if (z2 != j79Var2.P) {
                if (z2) {
                    return -1;
                }
                return 1;
            } else if (z2 && (i3 = j79Var.j) != (i4 = j79Var2.j)) {
                return i3 - i4;
            } else {
                i = j79Var.a.lastDrawnPosition;
                i2 = j79Var2.a.lastDrawnPosition;
            }
        } else {
            boolean z3 = j79Var.l;
            if (z3 != j79Var2.l) {
                if (z3) {
                    return -1;
                }
                return 1;
            }
            int i5 = j79Var.i;
            int i6 = j79Var2.i;
            if (i5 != i6) {
                return i6 - i5;
            }
            i = j79Var.a.lastDrawnPosition;
            i2 = j79Var2.a.lastDrawnPosition;
        }
        return i - i2;
    }
}

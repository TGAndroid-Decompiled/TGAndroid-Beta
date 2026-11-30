package defpackage;

import java.util.Comparator;
public final class b79 implements Comparator {
    public long a;

    @Override
    public final int compare(Object obj, Object obj2) {
        int i;
        int i2;
        int i3;
        int i4;
        c79 c79Var = (c79) obj;
        c79 c79Var2 = (c79) obj2;
        if (this.a >= 0) {
            boolean z = c79Var.l;
            if (z != c79Var2.l) {
                if (z) {
                    return -1;
                }
                return 1;
            }
            boolean z2 = c79Var.P;
            if (z2 != c79Var2.P) {
                if (z2) {
                    return -1;
                }
                return 1;
            } else if (z2 && (i3 = c79Var.j) != (i4 = c79Var2.j)) {
                return i3 - i4;
            } else {
                i = c79Var.a.lastDrawnPosition;
                i2 = c79Var2.a.lastDrawnPosition;
            }
        } else {
            boolean z3 = c79Var.l;
            if (z3 != c79Var2.l) {
                if (z3) {
                    return -1;
                }
                return 1;
            }
            int i5 = c79Var.i;
            int i6 = c79Var2.i;
            if (i5 != i6) {
                return i6 - i5;
            }
            i = c79Var.a.lastDrawnPosition;
            i2 = c79Var2.a.lastDrawnPosition;
        }
        return i - i2;
    }
}

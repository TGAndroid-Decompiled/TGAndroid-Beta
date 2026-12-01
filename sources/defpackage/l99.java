package defpackage;

import java.util.Comparator;
public final class l99 implements Comparator {
    public long a;

    @Override
    public final int compare(Object obj, Object obj2) {
        int i;
        int i2;
        int i3;
        int i4;
        m99 m99Var = (m99) obj;
        m99 m99Var2 = (m99) obj2;
        if (this.a >= 0) {
            boolean z = m99Var.l;
            if (z != m99Var2.l) {
                if (z) {
                    return -1;
                }
                return 1;
            }
            boolean z2 = m99Var.P;
            if (z2 != m99Var2.P) {
                if (z2) {
                    return -1;
                }
                return 1;
            } else if (z2 && (i3 = m99Var.j) != (i4 = m99Var2.j)) {
                return i3 - i4;
            } else {
                i = m99Var.a.lastDrawnPosition;
                i2 = m99Var2.a.lastDrawnPosition;
            }
        } else {
            boolean z3 = m99Var.l;
            if (z3 != m99Var2.l) {
                if (z3) {
                    return -1;
                }
                return 1;
            }
            int i5 = m99Var.i;
            int i6 = m99Var2.i;
            if (i5 != i6) {
                return i6 - i5;
            }
            i = m99Var.a.lastDrawnPosition;
            i2 = m99Var2.a.lastDrawnPosition;
        }
        return i - i2;
    }
}

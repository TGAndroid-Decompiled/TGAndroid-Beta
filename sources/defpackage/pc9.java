package defpackage;

import java.util.Comparator;
public final class pc9 implements Comparator {
    public long a;

    @Override
    public final int compare(Object obj, Object obj2) {
        int i;
        int i2;
        int i3;
        int i4;
        qc9 qc9Var = (qc9) obj;
        qc9 qc9Var2 = (qc9) obj2;
        if (this.a >= 0) {
            boolean z = qc9Var.l;
            if (z != qc9Var2.l) {
                if (z) {
                    return -1;
                }
                return 1;
            }
            boolean z2 = qc9Var.P;
            if (z2 != qc9Var2.P) {
                if (z2) {
                    return -1;
                }
                return 1;
            } else if (z2 && (i3 = qc9Var.j) != (i4 = qc9Var2.j)) {
                return i3 - i4;
            } else {
                i = qc9Var.a.lastDrawnPosition;
                i2 = qc9Var2.a.lastDrawnPosition;
            }
        } else {
            boolean z3 = qc9Var.l;
            if (z3 != qc9Var2.l) {
                if (z3) {
                    return -1;
                }
                return 1;
            }
            int i5 = qc9Var.i;
            int i6 = qc9Var2.i;
            if (i5 != i6) {
                return i6 - i5;
            }
            i = qc9Var.a.lastDrawnPosition;
            i2 = qc9Var2.a.lastDrawnPosition;
        }
        return i - i2;
    }
}

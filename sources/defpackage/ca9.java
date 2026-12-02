package defpackage;

import java.util.Comparator;
public final class ca9 implements Comparator {
    public long a;

    @Override
    public final int compare(Object obj, Object obj2) {
        int i;
        int i2;
        int i3;
        int i4;
        da9 da9Var = (da9) obj;
        da9 da9Var2 = (da9) obj2;
        if (this.a >= 0) {
            boolean z = da9Var.l;
            if (z != da9Var2.l) {
                if (z) {
                    return -1;
                }
                return 1;
            }
            boolean z2 = da9Var.P;
            if (z2 != da9Var2.P) {
                if (z2) {
                    return -1;
                }
                return 1;
            } else if (z2 && (i3 = da9Var.j) != (i4 = da9Var2.j)) {
                return i3 - i4;
            } else {
                i = da9Var.a.lastDrawnPosition;
                i2 = da9Var2.a.lastDrawnPosition;
            }
        } else {
            boolean z3 = da9Var.l;
            if (z3 != da9Var2.l) {
                if (z3) {
                    return -1;
                }
                return 1;
            }
            int i5 = da9Var.i;
            int i6 = da9Var2.i;
            if (i5 != i6) {
                return i6 - i5;
            }
            i = da9Var.a.lastDrawnPosition;
            i2 = da9Var2.a.lastDrawnPosition;
        }
        return i - i2;
    }
}

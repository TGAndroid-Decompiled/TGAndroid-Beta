package defpackage;

import java.util.Comparator;
public final class ud9 implements Comparator {
    public long a;

    @Override
    public final int compare(Object obj, Object obj2) {
        int i;
        int i2;
        int i3;
        int i4;
        vd9 vd9Var = (vd9) obj;
        vd9 vd9Var2 = (vd9) obj2;
        if (this.a >= 0) {
            boolean z = vd9Var.l;
            if (z != vd9Var2.l) {
                if (z) {
                    return -1;
                }
                return 1;
            }
            boolean z2 = vd9Var.P;
            if (z2 != vd9Var2.P) {
                if (z2) {
                    return -1;
                }
                return 1;
            } else if (z2 && (i3 = vd9Var.j) != (i4 = vd9Var2.j)) {
                return i3 - i4;
            } else {
                i = vd9Var.a.lastDrawnPosition;
                i2 = vd9Var2.a.lastDrawnPosition;
            }
        } else {
            boolean z3 = vd9Var.l;
            if (z3 != vd9Var2.l) {
                if (z3) {
                    return -1;
                }
                return 1;
            }
            int i5 = vd9Var.i;
            int i6 = vd9Var2.i;
            if (i5 != i6) {
                return i6 - i5;
            }
            i = vd9Var.a.lastDrawnPosition;
            i2 = vd9Var2.a.lastDrawnPosition;
        }
        return i - i2;
    }
}

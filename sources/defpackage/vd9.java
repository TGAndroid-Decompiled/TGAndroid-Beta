package defpackage;

import java.util.Comparator;
public final class vd9 implements Comparator {
    public long a;

    @Override
    public final int compare(Object obj, Object obj2) {
        int i;
        int i2;
        int i3;
        int i4;
        wd9 wd9Var = (wd9) obj;
        wd9 wd9Var2 = (wd9) obj2;
        if (this.a >= 0) {
            boolean z = wd9Var.l;
            if (z != wd9Var2.l) {
                if (z) {
                    return -1;
                }
                return 1;
            }
            boolean z2 = wd9Var.P;
            if (z2 != wd9Var2.P) {
                if (z2) {
                    return -1;
                }
                return 1;
            } else if (z2 && (i3 = wd9Var.j) != (i4 = wd9Var2.j)) {
                return i3 - i4;
            } else {
                i = wd9Var.a.lastDrawnPosition;
                i2 = wd9Var2.a.lastDrawnPosition;
            }
        } else {
            boolean z3 = wd9Var.l;
            if (z3 != wd9Var2.l) {
                if (z3) {
                    return -1;
                }
                return 1;
            }
            int i5 = wd9Var.i;
            int i6 = wd9Var2.i;
            if (i5 != i6) {
                return i6 - i5;
            }
            i = wd9Var.a.lastDrawnPosition;
            i2 = wd9Var2.a.lastDrawnPosition;
        }
        return i - i2;
    }
}

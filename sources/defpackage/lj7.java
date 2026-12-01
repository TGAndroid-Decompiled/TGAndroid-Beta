package defpackage;

import android.util.SparseArray;
public final class lj7 {
    public final SparseArray a;
    public yy3 b;

    public lj7(int i) {
        this.a = new SparseArray(i);
    }

    public final void a(yy3 yy3Var, int i, int i2) {
        int a = yy3Var.a(i);
        SparseArray sparseArray = this.a;
        lj7 lj7Var = (lj7) sparseArray.get(a);
        if (lj7Var == null) {
            lj7Var = new lj7(1);
            sparseArray.put(yy3Var.a(i), lj7Var);
        }
        if (i2 > i) {
            lj7Var.a(yy3Var, i + 1, i2);
        } else {
            lj7Var.b = yy3Var;
        }
    }
}

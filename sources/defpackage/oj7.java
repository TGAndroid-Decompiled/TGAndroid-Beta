package defpackage;

import android.util.SparseArray;
public final class oj7 {
    public final SparseArray a;
    public vz3 b;

    public oj7(int i) {
        this.a = new SparseArray(i);
    }

    public final void a(vz3 vz3Var, int i, int i2) {
        int a = vz3Var.a(i);
        SparseArray sparseArray = this.a;
        oj7 oj7Var = (oj7) sparseArray.get(a);
        if (oj7Var == null) {
            oj7Var = new oj7(1);
            sparseArray.put(vz3Var.a(i), oj7Var);
        }
        if (i2 > i) {
            oj7Var.a(vz3Var, i + 1, i2);
        } else {
            oj7Var.b = vz3Var;
        }
    }
}

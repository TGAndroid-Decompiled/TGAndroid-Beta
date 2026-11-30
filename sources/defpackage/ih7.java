package defpackage;

import android.util.SparseArray;
public final class ih7 {
    public final SparseArray a;
    public yx3 b;

    public ih7(int i) {
        this.a = new SparseArray(i);
    }

    public final void a(yx3 yx3Var, int i, int i2) {
        int a = yx3Var.a(i);
        SparseArray sparseArray = this.a;
        ih7 ih7Var = (ih7) sparseArray.get(a);
        if (ih7Var == null) {
            ih7Var = new ih7(1);
            sparseArray.put(yx3Var.a(i), ih7Var);
        }
        if (i2 > i) {
            ih7Var.a(yx3Var, i + 1, i2);
        } else {
            ih7Var.b = yx3Var;
        }
    }
}

package defpackage;

import android.util.SparseArray;
public final class ql7 {
    public final SparseArray a;
    public a04 b;

    public ql7(int i) {
        this.a = new SparseArray(i);
    }

    public final void a(a04 a04Var, int i, int i2) {
        int a = a04Var.a(i);
        SparseArray sparseArray = this.a;
        ql7 ql7Var = (ql7) sparseArray.get(a);
        if (ql7Var == null) {
            ql7Var = new ql7(1);
            sparseArray.put(a04Var.a(i), ql7Var);
        }
        if (i2 > i) {
            ql7Var.a(a04Var, i + 1, i2);
        } else {
            ql7Var.b = a04Var;
        }
    }
}

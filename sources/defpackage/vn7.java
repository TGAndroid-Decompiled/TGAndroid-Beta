package defpackage;

import android.util.SparseArray;
public final class vn7 {
    public final SparseArray a;
    public r04 b;

    public vn7(int i) {
        this.a = new SparseArray(i);
    }

    public final void a(r04 r04Var, int i, int i2) {
        int a = r04Var.a(i);
        SparseArray sparseArray = this.a;
        vn7 vn7Var = (vn7) sparseArray.get(a);
        if (vn7Var == null) {
            vn7Var = new vn7(1);
            sparseArray.put(r04Var.a(i), vn7Var);
        }
        if (i2 > i) {
            vn7Var.a(r04Var, i + 1, i2);
        } else {
            vn7Var.b = r04Var;
        }
    }
}

package defpackage;

import android.util.SparseArray;
public final class tm7 {
    public final SparseArray a;
    public r04 b;

    public tm7(int i) {
        this.a = new SparseArray(i);
    }

    public final void a(r04 r04Var, int i, int i2) {
        int a = r04Var.a(i);
        SparseArray sparseArray = this.a;
        tm7 tm7Var = (tm7) sparseArray.get(a);
        if (tm7Var == null) {
            tm7Var = new tm7(1);
            sparseArray.put(r04Var.a(i), tm7Var);
        }
        if (i2 > i) {
            tm7Var.a(r04Var, i + 1, i2);
        } else {
            tm7Var.b = r04Var;
        }
    }
}

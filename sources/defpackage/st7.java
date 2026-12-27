package defpackage;

import android.util.SparseArray;
public final class st7 {
    public final SparseArray a;
    public o44 b;

    public st7(int i) {
        this.a = new SparseArray(i);
    }

    public final void a(o44 o44Var, int i, int i2) {
        int a = o44Var.a(i);
        SparseArray sparseArray = this.a;
        st7 st7Var = (st7) sparseArray.get(a);
        if (st7Var == null) {
            st7Var = new st7(1);
            sparseArray.put(o44Var.a(i), st7Var);
        }
        if (i2 > i) {
            st7Var.a(o44Var, i + 1, i2);
        } else {
            st7Var.b = o44Var;
        }
    }
}

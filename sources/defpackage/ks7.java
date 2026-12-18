package defpackage;

import android.util.SparseArray;
public final class ks7 {
    public final SparseArray a;
    public l34 b;

    public ks7(int i) {
        this.a = new SparseArray(i);
    }

    public final void a(l34 l34Var, int i, int i2) {
        int a = l34Var.a(i);
        SparseArray sparseArray = this.a;
        ks7 ks7Var = (ks7) sparseArray.get(a);
        if (ks7Var == null) {
            ks7Var = new ks7(1);
            sparseArray.put(l34Var.a(i), ks7Var);
        }
        if (i2 > i) {
            ks7Var.a(l34Var, i + 1, i2);
        } else {
            ks7Var.b = l34Var;
        }
    }
}

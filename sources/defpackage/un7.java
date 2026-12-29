package defpackage;

import android.util.SparseArray;
public final class un7 {
    public final SparseArray a;
    public m14 b;

    public un7(int i) {
        this.a = new SparseArray(i);
    }

    public final void a(m14 m14Var, int i, int i2) {
        int a = m14Var.a(i);
        SparseArray sparseArray = this.a;
        un7 un7Var = (un7) sparseArray.get(a);
        if (un7Var == null) {
            un7Var = new un7(1);
            sparseArray.put(m14Var.a(i), un7Var);
        }
        if (i2 > i) {
            un7Var.a(m14Var, i + 1, i2);
        } else {
            un7Var.b = m14Var;
        }
    }
}

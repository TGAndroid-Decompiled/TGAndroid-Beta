package defpackage;

import android.util.SparseArray;
public final class mj7 {
    public final SparseArray a;
    public zy3 b;

    public mj7(int i) {
        this.a = new SparseArray(i);
    }

    public final void a(zy3 zy3Var, int i, int i2) {
        int a = zy3Var.a(i);
        SparseArray sparseArray = this.a;
        mj7 mj7Var = (mj7) sparseArray.get(a);
        if (mj7Var == null) {
            mj7Var = new mj7(1);
            sparseArray.put(zy3Var.a(i), mj7Var);
        }
        if (i2 > i) {
            mj7Var.a(zy3Var, i + 1, i2);
        } else {
            mj7Var.b = zy3Var;
        }
    }
}

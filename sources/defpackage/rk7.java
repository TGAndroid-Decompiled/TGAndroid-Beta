package defpackage;

import android.util.SparseArray;
public final class rk7 {
    public final SparseArray a;
    public uz3 b;

    public rk7(int i) {
        this.a = new SparseArray(i);
    }

    public final void a(uz3 uz3Var, int i, int i2) {
        int a = uz3Var.a(i);
        SparseArray sparseArray = this.a;
        rk7 rk7Var = (rk7) sparseArray.get(a);
        if (rk7Var == null) {
            rk7Var = new rk7(1);
            sparseArray.put(uz3Var.a(i), rk7Var);
        }
        if (i2 > i) {
            rk7Var.a(uz3Var, i + 1, i2);
        } else {
            rk7Var.b = uz3Var;
        }
    }
}

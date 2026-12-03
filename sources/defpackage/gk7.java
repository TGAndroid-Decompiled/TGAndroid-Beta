package defpackage;

import android.util.SparseArray;
public final class gk7 {
    public final SparseArray a;
    public uz3 b;

    public gk7(int i) {
        this.a = new SparseArray(i);
    }

    public final void a(uz3 uz3Var, int i, int i2) {
        int a = uz3Var.a(i);
        SparseArray sparseArray = this.a;
        gk7 gk7Var = (gk7) sparseArray.get(a);
        if (gk7Var == null) {
            gk7Var = new gk7(1);
            sparseArray.put(uz3Var.a(i), gk7Var);
        }
        if (i2 > i) {
            gk7Var.a(uz3Var, i + 1, i2);
        } else {
            gk7Var.b = uz3Var;
        }
    }
}

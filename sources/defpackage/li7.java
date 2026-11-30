package defpackage;

import android.util.SparseArray;
public final class li7 {
    public final SparseArray a;
    public by3 b;

    public li7(int i) {
        this.a = new SparseArray(i);
    }

    public final void a(by3 by3Var, int i, int i2) {
        int a = by3Var.a(i);
        SparseArray sparseArray = this.a;
        li7 li7Var = (li7) sparseArray.get(a);
        if (li7Var == null) {
            li7Var = new li7(1);
            sparseArray.put(by3Var.a(i), li7Var);
        }
        if (i2 > i) {
            li7Var.a(by3Var, i + 1, i2);
        } else {
            li7Var.b = by3Var;
        }
    }
}

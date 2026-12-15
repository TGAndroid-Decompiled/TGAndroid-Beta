package defpackage;

import android.util.SparseArray;
public final class qm7 {
    public final SparseArray a;
    public q04 b;

    public qm7(int i) {
        this.a = new SparseArray(i);
    }

    public final void a(q04 q04Var, int i, int i2) {
        int a = q04Var.a(i);
        SparseArray sparseArray = this.a;
        qm7 qm7Var = (qm7) sparseArray.get(a);
        if (qm7Var == null) {
            qm7Var = new qm7(1);
            sparseArray.put(q04Var.a(i), qm7Var);
        }
        if (i2 > i) {
            qm7Var.a(q04Var, i + 1, i2);
        } else {
            qm7Var.b = q04Var;
        }
    }
}

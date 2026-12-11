package defpackage;

import android.util.SparseArray;
public final class rf9 {
    public final SparseArray a = new SparseArray();
    public int b = 0;

    public final void a() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.a;
            if (i < sparseArray.size()) {
                ((qf9) sparseArray.valueAt(i)).a.clear();
                i++;
            } else {
                return;
            }
        }
    }

    public final qf9 b(int i) {
        SparseArray sparseArray = this.a;
        qf9 qf9Var = (qf9) sparseArray.get(i);
        if (qf9Var == null) {
            qf9 qf9Var2 = new qf9();
            sparseArray.put(i, qf9Var2);
            return qf9Var2;
        }
        return qf9Var;
    }
}

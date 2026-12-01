package defpackage;

import android.util.SparseArray;
public final class rc9 {
    public final SparseArray a = new SparseArray();
    public int b = 0;

    public final void a() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.a;
            if (i < sparseArray.size()) {
                ((qc9) sparseArray.valueAt(i)).a.clear();
                i++;
            } else {
                return;
            }
        }
    }

    public final qc9 b(int i) {
        SparseArray sparseArray = this.a;
        qc9 qc9Var = (qc9) sparseArray.get(i);
        if (qc9Var == null) {
            qc9 qc9Var2 = new qc9();
            sparseArray.put(i, qc9Var2);
            return qc9Var2;
        }
        return qc9Var;
    }
}

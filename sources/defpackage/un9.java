package defpackage;

import android.util.SparseArray;
public final class un9 {
    public final SparseArray a = new SparseArray();
    public int b = 0;

    public final void a() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.a;
            if (i < sparseArray.size()) {
                ((tn9) sparseArray.valueAt(i)).a.clear();
                i++;
            } else {
                return;
            }
        }
    }

    public final tn9 b(int i) {
        SparseArray sparseArray = this.a;
        tn9 tn9Var = (tn9) sparseArray.get(i);
        if (tn9Var == null) {
            tn9 tn9Var2 = new tn9();
            sparseArray.put(i, tn9Var2);
            return tn9Var2;
        }
        return tn9Var;
    }
}

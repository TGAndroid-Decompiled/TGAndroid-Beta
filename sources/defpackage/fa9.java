package defpackage;

import android.util.SparseArray;
public final class fa9 {
    public final SparseArray a = new SparseArray();
    public int b = 0;

    public final void a() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.a;
            if (i < sparseArray.size()) {
                ((ea9) sparseArray.valueAt(i)).a.clear();
                i++;
            } else {
                return;
            }
        }
    }

    public final ea9 b(int i) {
        SparseArray sparseArray = this.a;
        ea9 ea9Var = (ea9) sparseArray.get(i);
        if (ea9Var == null) {
            ea9 ea9Var2 = new ea9();
            sparseArray.put(i, ea9Var2);
            return ea9Var2;
        }
        return ea9Var;
    }
}

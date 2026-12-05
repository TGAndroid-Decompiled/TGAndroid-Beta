package defpackage;

import android.util.SparseArray;
public final class me9 {
    public final SparseArray a = new SparseArray();
    public int b = 0;

    public final void a() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.a;
            if (i < sparseArray.size()) {
                ((le9) sparseArray.valueAt(i)).a.clear();
                i++;
            } else {
                return;
            }
        }
    }

    public final le9 b(int i) {
        SparseArray sparseArray = this.a;
        le9 le9Var = (le9) sparseArray.get(i);
        if (le9Var == null) {
            le9 le9Var2 = new le9();
            sparseArray.put(i, le9Var2);
            return le9Var2;
        }
        return le9Var;
    }
}

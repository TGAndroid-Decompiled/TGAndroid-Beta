package defpackage;

import android.util.SparseArray;
public final class hd9 {
    public final SparseArray a = new SparseArray();
    public int b = 0;

    public final void a() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.a;
            if (i < sparseArray.size()) {
                ((gd9) sparseArray.valueAt(i)).a.clear();
                i++;
            } else {
                return;
            }
        }
    }

    public final gd9 b(int i) {
        SparseArray sparseArray = this.a;
        gd9 gd9Var = (gd9) sparseArray.get(i);
        if (gd9Var == null) {
            gd9 gd9Var2 = new gd9();
            sparseArray.put(i, gd9Var2);
            return gd9Var2;
        }
        return gd9Var;
    }
}

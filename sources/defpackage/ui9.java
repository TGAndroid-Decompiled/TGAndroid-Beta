package defpackage;

import android.util.SparseArray;
public final class ui9 {
    public final SparseArray a = new SparseArray();
    public int b = 0;

    public final void a() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.a;
            if (i < sparseArray.size()) {
                ((ti9) sparseArray.valueAt(i)).a.clear();
                i++;
            } else {
                return;
            }
        }
    }

    public final ti9 b(int i) {
        SparseArray sparseArray = this.a;
        ti9 ti9Var = (ti9) sparseArray.get(i);
        if (ti9Var == null) {
            ti9 ti9Var2 = new ti9();
            sparseArray.put(i, ti9Var2);
            return ti9Var2;
        }
        return ti9Var;
    }
}

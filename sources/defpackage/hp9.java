package defpackage;

import android.util.SparseArray;
public final class hp9 {
    public final SparseArray a = new SparseArray();
    public int b = 0;

    public final void a() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.a;
            if (i < sparseArray.size()) {
                ((gp9) sparseArray.valueAt(i)).a.clear();
                i++;
            } else {
                return;
            }
        }
    }

    public final gp9 b(int i) {
        SparseArray sparseArray = this.a;
        gp9 gp9Var = (gp9) sparseArray.get(i);
        if (gp9Var == null) {
            gp9 gp9Var2 = new gp9();
            sparseArray.put(i, gp9Var2);
            return gp9Var2;
        }
        return gp9Var;
    }
}

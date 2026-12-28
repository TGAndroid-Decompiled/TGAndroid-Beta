package defpackage;

import android.util.SparseArray;
public final class cg9 {
    public final SparseArray a = new SparseArray();
    public int b = 0;

    public final void a() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.a;
            if (i < sparseArray.size()) {
                ((bg9) sparseArray.valueAt(i)).a.clear();
                i++;
            } else {
                return;
            }
        }
    }

    public final bg9 b(int i) {
        SparseArray sparseArray = this.a;
        bg9 bg9Var = (bg9) sparseArray.get(i);
        if (bg9Var == null) {
            bg9 bg9Var2 = new bg9();
            sparseArray.put(i, bg9Var2);
            return bg9Var2;
        }
        return bg9Var;
    }
}

package defpackage;

import android.util.SparseArray;
public final class mb9 {
    public final SparseArray a = new SparseArray();
    public int b = 0;

    public final void a() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.a;
            if (i < sparseArray.size()) {
                ((lb9) sparseArray.valueAt(i)).a.clear();
                i++;
            } else {
                return;
            }
        }
    }

    public final lb9 b(int i) {
        SparseArray sparseArray = this.a;
        lb9 lb9Var = (lb9) sparseArray.get(i);
        if (lb9Var == null) {
            lb9 lb9Var2 = new lb9();
            sparseArray.put(i, lb9Var2);
            return lb9Var2;
        }
        return lb9Var;
    }
}

package defpackage;

import android.util.SparseArray;
public final class pa9 {
    public final SparseArray a = new SparseArray();
    public int b = 0;

    public final void a() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.a;
            if (i < sparseArray.size()) {
                ((oa9) sparseArray.valueAt(i)).a.clear();
                i++;
            } else {
                return;
            }
        }
    }

    public final oa9 b(int i) {
        SparseArray sparseArray = this.a;
        oa9 oa9Var = (oa9) sparseArray.get(i);
        if (oa9Var == null) {
            oa9 oa9Var2 = new oa9();
            sparseArray.put(i, oa9Var2);
            return oa9Var2;
        }
        return oa9Var;
    }
}

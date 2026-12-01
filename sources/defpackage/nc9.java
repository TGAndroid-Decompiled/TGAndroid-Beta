package defpackage;

import android.util.SparseArray;
public final class nc9 {
    public final SparseArray a = new SparseArray();
    public int b = 0;

    public final void a() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.a;
            if (i < sparseArray.size()) {
                ((mc9) sparseArray.valueAt(i)).a.clear();
                i++;
            } else {
                return;
            }
        }
    }

    public final mc9 b(int i) {
        SparseArray sparseArray = this.a;
        mc9 mc9Var = (mc9) sparseArray.get(i);
        if (mc9Var == null) {
            mc9 mc9Var2 = new mc9();
            sparseArray.put(i, mc9Var2);
            return mc9Var2;
        }
        return mc9Var;
    }
}

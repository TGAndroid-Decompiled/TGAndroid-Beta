package defpackage;

import android.util.SparseArray;
public final class jc9 {
    public final SparseArray a = new SparseArray();
    public int b = 0;

    public final void a() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.a;
            if (i < sparseArray.size()) {
                ((ic9) sparseArray.valueAt(i)).a.clear();
                i++;
            } else {
                return;
            }
        }
    }

    public final ic9 b(int i) {
        SparseArray sparseArray = this.a;
        ic9 ic9Var = (ic9) sparseArray.get(i);
        if (ic9Var == null) {
            ic9 ic9Var2 = new ic9();
            sparseArray.put(i, ic9Var2);
            return ic9Var2;
        }
        return ic9Var;
    }
}

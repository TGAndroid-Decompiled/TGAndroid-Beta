package defpackage;

import android.util.SparseArray;
public final class qc9 {
    public final SparseArray a = new SparseArray();
    public int b = 0;

    public final void a() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.a;
            if (i < sparseArray.size()) {
                ((pc9) sparseArray.valueAt(i)).a.clear();
                i++;
            } else {
                return;
            }
        }
    }

    public final pc9 b(int i) {
        SparseArray sparseArray = this.a;
        pc9 pc9Var = (pc9) sparseArray.get(i);
        if (pc9Var == null) {
            pc9 pc9Var2 = new pc9();
            sparseArray.put(i, pc9Var2);
            return pc9Var2;
        }
        return pc9Var;
    }
}

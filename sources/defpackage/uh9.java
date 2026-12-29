package defpackage;

import android.util.SparseArray;
public final class uh9 {
    public final SparseArray a = new SparseArray();
    public int b = 0;

    public final void a() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.a;
            if (i < sparseArray.size()) {
                ((th9) sparseArray.valueAt(i)).a.clear();
                i++;
            } else {
                return;
            }
        }
    }

    public final th9 b(int i) {
        SparseArray sparseArray = this.a;
        th9 th9Var = (th9) sparseArray.get(i);
        if (th9Var == null) {
            th9 th9Var2 = new th9();
            sparseArray.put(i, th9Var2);
            return th9Var2;
        }
        return th9Var;
    }
}

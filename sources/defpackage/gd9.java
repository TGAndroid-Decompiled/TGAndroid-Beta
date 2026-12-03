package defpackage;

import android.util.SparseArray;
public final class gd9 {
    public final SparseArray a = new SparseArray();
    public int b = 0;

    public final void a() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.a;
            if (i < sparseArray.size()) {
                ((fd9) sparseArray.valueAt(i)).a.clear();
                i++;
            } else {
                return;
            }
        }
    }

    public final fd9 b(int i) {
        SparseArray sparseArray = this.a;
        fd9 fd9Var = (fd9) sparseArray.get(i);
        if (fd9Var == null) {
            fd9 fd9Var2 = new fd9();
            sparseArray.put(i, fd9Var2);
            return fd9Var2;
        }
        return fd9Var;
    }
}

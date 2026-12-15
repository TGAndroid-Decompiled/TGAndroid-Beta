package defpackage;

import android.util.SparseArray;
public final class tg9 {
    public final SparseArray a = new SparseArray();
    public int b = 0;

    public final void a() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.a;
            if (i < sparseArray.size()) {
                ((sg9) sparseArray.valueAt(i)).a.clear();
                i++;
            } else {
                return;
            }
        }
    }

    public final sg9 b(int i) {
        SparseArray sparseArray = this.a;
        sg9 sg9Var = (sg9) sparseArray.get(i);
        if (sg9Var == null) {
            sg9 sg9Var2 = new sg9();
            sparseArray.put(i, sg9Var2);
            return sg9Var2;
        }
        return sg9Var;
    }
}

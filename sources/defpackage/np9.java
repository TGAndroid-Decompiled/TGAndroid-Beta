package defpackage;

import android.util.SparseArray;
public final class np9 {
    public final SparseArray a = new SparseArray();
    public int b = 0;

    public final void a() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.a;
            if (i < sparseArray.size()) {
                ((mp9) sparseArray.valueAt(i)).a.clear();
                i++;
            } else {
                return;
            }
        }
    }

    public final mp9 b(int i) {
        SparseArray sparseArray = this.a;
        mp9 mp9Var = (mp9) sparseArray.get(i);
        if (mp9Var == null) {
            mp9 mp9Var2 = new mp9();
            sparseArray.put(i, mp9Var2);
            return mp9Var2;
        }
        return mp9Var;
    }
}

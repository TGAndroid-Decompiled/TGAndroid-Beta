package defpackage;

import android.util.SparseArray;
public final class ag9 {
    public final SparseArray a = new SparseArray();
    public int b = 0;

    public final void a() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.a;
            if (i < sparseArray.size()) {
                ((zf9) sparseArray.valueAt(i)).a.clear();
                i++;
            } else {
                return;
            }
        }
    }

    public final zf9 b(int i) {
        SparseArray sparseArray = this.a;
        zf9 zf9Var = (zf9) sparseArray.get(i);
        if (zf9Var == null) {
            zf9 zf9Var2 = new zf9();
            sparseArray.put(i, zf9Var2);
            return zf9Var2;
        }
        return zf9Var;
    }
}

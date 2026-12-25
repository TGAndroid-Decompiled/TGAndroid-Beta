package defpackage;

import android.util.SparseArray;
public final class no9 {
    public final SparseArray a = new SparseArray();
    public int b = 0;

    public final void a() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.a;
            if (i < sparseArray.size()) {
                ((mo9) sparseArray.valueAt(i)).a.clear();
                i++;
            } else {
                return;
            }
        }
    }

    public final mo9 b(int i) {
        SparseArray sparseArray = this.a;
        mo9 mo9Var = (mo9) sparseArray.get(i);
        if (mo9Var == null) {
            mo9 mo9Var2 = new mo9();
            sparseArray.put(i, mo9Var2);
            return mo9Var2;
        }
        return mo9Var;
    }
}

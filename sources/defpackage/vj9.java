package defpackage;

import android.util.SparseArray;
public final class vj9 implements Runnable {
    public final byte a;
    public final wj9 b;

    public vj9(wj9 wj9Var, byte b) {
        this.a = b;
        this.b = wj9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wj9 wj9Var = this.b;
        switch (b) {
            case 0:
                SparseArray sparseArray = wj9Var.n;
                int size = sparseArray.size();
                for (int i = 0; i < size; i++) {
                    ((zj9) sparseArray.valueAt(i)).getClass();
                    zj9.a(null, null);
                }
                sparseArray.clear();
                return;
            default:
                ck9 ck9Var = wj9Var.r;
                if (ck9Var.E == wj9Var) {
                    ck9Var.p();
                    return;
                }
                return;
        }
    }
}

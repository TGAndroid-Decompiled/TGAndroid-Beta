package defpackage;

import android.util.SparseArray;
public final class gb9 implements Runnable {
    public final byte a;
    public final hb9 b;

    public gb9(hb9 hb9Var, byte b) {
        this.a = b;
        this.b = hb9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hb9 hb9Var = this.b;
        switch (b) {
            case 0:
                SparseArray sparseArray = hb9Var.n;
                int size = sparseArray.size();
                for (int i = 0; i < size; i++) {
                    ((kb9) sparseArray.valueAt(i)).getClass();
                    kb9.a(null, null);
                }
                sparseArray.clear();
                return;
            default:
                nb9 nb9Var = hb9Var.r;
                if (nb9Var.E == hb9Var) {
                    nb9Var.p();
                    return;
                }
                return;
        }
    }
}

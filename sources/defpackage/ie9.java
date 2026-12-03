package defpackage;

import android.util.SparseArray;
public final class ie9 implements Runnable {
    public final byte a;
    public final je9 b;

    public ie9(je9 je9Var, byte b) {
        this.a = b;
        this.b = je9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        je9 je9Var = this.b;
        switch (b) {
            case 0:
                SparseArray sparseArray = je9Var.n;
                int size = sparseArray.size();
                for (int i = 0; i < size; i++) {
                    ((me9) sparseArray.valueAt(i)).getClass();
                    me9.a(null, null);
                }
                sparseArray.clear();
                return;
            default:
                pe9 pe9Var = je9Var.r;
                if (pe9Var.E == je9Var) {
                    pe9Var.p();
                    return;
                }
                return;
        }
    }
}

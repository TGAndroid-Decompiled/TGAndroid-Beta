package defpackage;

import android.util.SparseArray;
public final class he9 implements Runnable {
    public final byte a;
    public final ie9 b;

    public he9(ie9 ie9Var, byte b) {
        this.a = b;
        this.b = ie9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ie9 ie9Var = this.b;
        switch (b) {
            case 0:
                SparseArray sparseArray = ie9Var.n;
                int size = sparseArray.size();
                for (int i = 0; i < size; i++) {
                    ((le9) sparseArray.valueAt(i)).getClass();
                    le9.a(null, null);
                }
                sparseArray.clear();
                return;
            default:
                oe9 oe9Var = ie9Var.r;
                if (oe9Var.E == ie9Var) {
                    oe9Var.p();
                    return;
                }
                return;
        }
    }
}

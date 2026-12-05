package defpackage;

import android.util.SparseArray;
public final class nf9 implements Runnable {
    public final byte a;
    public final of9 b;

    public nf9(of9 of9Var, byte b) {
        this.a = b;
        this.b = of9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        of9 of9Var = this.b;
        switch (b) {
            case 0:
                SparseArray sparseArray = of9Var.n;
                int size = sparseArray.size();
                for (int i = 0; i < size; i++) {
                    ((rf9) sparseArray.valueAt(i)).getClass();
                    rf9.a(null, null);
                }
                sparseArray.clear();
                return;
            default:
                uf9 uf9Var = of9Var.r;
                if (uf9Var.E == of9Var) {
                    uf9Var.p();
                    return;
                }
                return;
        }
    }
}

package defpackage;

import android.util.SparseArray;
public final class uh9 implements Runnable {
    public final byte a;
    public final vh9 b;

    public uh9(vh9 vh9Var, byte b) {
        this.a = b;
        this.b = vh9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vh9 vh9Var = this.b;
        switch (b) {
            case 0:
                SparseArray sparseArray = vh9Var.n;
                int size = sparseArray.size();
                for (int i = 0; i < size; i++) {
                    ((yh9) sparseArray.valueAt(i)).getClass();
                    yh9.a(null, null);
                }
                sparseArray.clear();
                return;
            default:
                bi9 bi9Var = vh9Var.r;
                if (bi9Var.E == vh9Var) {
                    bi9Var.p();
                    return;
                }
                return;
        }
    }
}

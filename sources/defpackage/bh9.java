package defpackage;

import android.util.SparseArray;
public final class bh9 implements Runnable {
    public final byte a;
    public final ch9 b;

    public bh9(ch9 ch9Var, byte b) {
        this.a = b;
        this.b = ch9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ch9 ch9Var = this.b;
        switch (b) {
            case 0:
                SparseArray sparseArray = ch9Var.n;
                int size = sparseArray.size();
                for (int i = 0; i < size; i++) {
                    ((fh9) sparseArray.valueAt(i)).getClass();
                    fh9.a(null, null);
                }
                sparseArray.clear();
                return;
            default:
                ih9 ih9Var = ch9Var.r;
                if (ih9Var.E == ch9Var) {
                    ih9Var.p();
                    return;
                }
                return;
        }
    }
}

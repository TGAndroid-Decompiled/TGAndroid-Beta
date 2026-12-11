package defpackage;

import android.util.SparseArray;
public final class sg9 implements Runnable {
    public final byte a;
    public final tg9 b;

    public sg9(tg9 tg9Var, byte b) {
        this.a = b;
        this.b = tg9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tg9 tg9Var = this.b;
        switch (b) {
            case 0:
                SparseArray sparseArray = tg9Var.n;
                int size = sparseArray.size();
                for (int i = 0; i < size; i++) {
                    ((wg9) sparseArray.valueAt(i)).getClass();
                    wg9.a(null, null);
                }
                sparseArray.clear();
                return;
            default:
                zg9 zg9Var = tg9Var.r;
                if (zg9Var.E == tg9Var) {
                    zg9Var.p();
                    return;
                }
                return;
        }
    }
}

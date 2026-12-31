package defpackage;

import android.util.SparseArray;
public final class ld9 implements Runnable {
    public final byte a;
    public final md9 b;

    public ld9(md9 md9Var, byte b) {
        this.a = b;
        this.b = md9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        md9 md9Var = this.b;
        switch (b) {
            case 0:
                SparseArray sparseArray = md9Var.n;
                int size = sparseArray.size();
                for (int i = 0; i < size; i++) {
                    ((pd9) sparseArray.valueAt(i)).getClass();
                    pd9.a(null, null);
                }
                sparseArray.clear();
                return;
            default:
                sd9 sd9Var = md9Var.r;
                if (sd9Var.H == md9Var) {
                    sd9Var.p();
                    return;
                }
                return;
        }
    }
}

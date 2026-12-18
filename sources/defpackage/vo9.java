package defpackage;

import android.util.SparseArray;
public final class vo9 implements Runnable {
    public final byte a;
    public final wo9 b;

    public vo9(wo9 wo9Var, byte b) {
        this.a = b;
        this.b = wo9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wo9 wo9Var = this.b;
        switch (b) {
            case 0:
                SparseArray sparseArray = wo9Var.n;
                int size = sparseArray.size();
                for (int i = 0; i < size; i++) {
                    ((zo9) sparseArray.valueAt(i)).getClass();
                    zo9.a(null, null);
                }
                sparseArray.clear();
                return;
            default:
                cp9 cp9Var = wo9Var.r;
                if (cp9Var.H == wo9Var) {
                    cp9Var.p();
                    return;
                }
                return;
        }
    }
}

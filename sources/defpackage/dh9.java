package defpackage;

import android.util.SparseArray;
public final class dh9 implements Runnable {
    public final byte a;
    public final eh9 b;

    public dh9(eh9 eh9Var, byte b) {
        this.a = b;
        this.b = eh9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        eh9 eh9Var = this.b;
        switch (b) {
            case 0:
                SparseArray sparseArray = eh9Var.n;
                int size = sparseArray.size();
                for (int i = 0; i < size; i++) {
                    ((hh9) sparseArray.valueAt(i)).getClass();
                    hh9.a(null, null);
                }
                sparseArray.clear();
                return;
            default:
                kh9 kh9Var = eh9Var.r;
                if (kh9Var.H == eh9Var) {
                    kh9Var.p();
                    return;
                }
                return;
        }
    }
}

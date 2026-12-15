package defpackage;

import android.util.SparseArray;
public final class ai9 implements Runnable {
    public final byte a;
    public final bi9 b;

    public ai9(bi9 bi9Var, byte b) {
        this.a = b;
        this.b = bi9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bi9 bi9Var = this.b;
        switch (b) {
            case 0:
                SparseArray sparseArray = bi9Var.n;
                int size = sparseArray.size();
                for (int i = 0; i < size; i++) {
                    ((ei9) sparseArray.valueAt(i)).getClass();
                    ei9.a(null, null);
                }
                sparseArray.clear();
                return;
            default:
                hi9 hi9Var = bi9Var.r;
                if (hi9Var.E == bi9Var) {
                    hi9Var.p();
                    return;
                }
                return;
        }
    }
}

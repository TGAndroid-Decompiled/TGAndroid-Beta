package defpackage;

import android.util.SparseArray;
public final class nc9 implements Runnable {
    public final byte a;
    public final oc9 b;

    public nc9(oc9 oc9Var, byte b) {
        this.a = b;
        this.b = oc9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        oc9 oc9Var = this.b;
        switch (b) {
            case 0:
                SparseArray sparseArray = oc9Var.n;
                int size = sparseArray.size();
                for (int i = 0; i < size; i++) {
                    ((rc9) sparseArray.valueAt(i)).getClass();
                    rc9.a(null, null);
                }
                sparseArray.clear();
                return;
            default:
                uc9 uc9Var = oc9Var.r;
                if (uc9Var.E == oc9Var) {
                    uc9Var.p();
                    return;
                }
                return;
        }
    }
}

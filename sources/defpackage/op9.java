package defpackage;

import android.util.SparseArray;
public final class op9 implements Runnable {
    public final byte a;
    public final pp9 b;

    public op9(pp9 pp9Var, byte b) {
        this.a = b;
        this.b = pp9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pp9 pp9Var = this.b;
        switch (b) {
            case 0:
                SparseArray sparseArray = pp9Var.n;
                int size = sparseArray.size();
                for (int i = 0; i < size; i++) {
                    ((sp9) sparseArray.valueAt(i)).getClass();
                    sp9.a(null, null);
                }
                sparseArray.clear();
                return;
            default:
                vp9 vp9Var = pp9Var.r;
                if (vp9Var.H == pp9Var) {
                    vp9Var.p();
                    return;
                }
                return;
        }
    }
}

package defpackage;

import android.util.SparseArray;
public final class qb9 implements Runnable {
    public final byte a;
    public final rb9 b;

    public qb9(rb9 rb9Var, byte b) {
        this.a = b;
        this.b = rb9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rb9 rb9Var = this.b;
        switch (b) {
            case 0:
                SparseArray sparseArray = rb9Var.n;
                int size = sparseArray.size();
                for (int i = 0; i < size; i++) {
                    ((ub9) sparseArray.valueAt(i)).getClass();
                    ub9.a(null, null);
                }
                sparseArray.clear();
                return;
            default:
                xb9 xb9Var = rb9Var.r;
                if (xb9Var.E == rb9Var) {
                    xb9Var.p();
                    return;
                }
                return;
        }
    }
}

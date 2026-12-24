package defpackage;

import android.util.SparseArray;
public final class oq9 implements Runnable {
    public final byte a;
    public final pq9 b;

    public oq9(pq9 pq9Var, byte b) {
        this.a = b;
        this.b = pq9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pq9 pq9Var = this.b;
        switch (b) {
            case 0:
                SparseArray sparseArray = pq9Var.n;
                int size = sparseArray.size();
                for (int i = 0; i < size; i++) {
                    ((sq9) sparseArray.valueAt(i)).getClass();
                    sq9.a(null, null);
                }
                sparseArray.clear();
                return;
            default:
                vq9 vq9Var = pq9Var.r;
                if (vq9Var.H == pq9Var) {
                    vq9Var.p();
                    return;
                }
                return;
        }
    }
}

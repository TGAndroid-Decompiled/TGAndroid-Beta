package defpackage;

import android.util.SparseArray;
public final class iq9 implements Runnable {
    public final byte a;
    public final jq9 b;

    public iq9(jq9 jq9Var, byte b) {
        this.a = b;
        this.b = jq9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jq9 jq9Var = this.b;
        switch (b) {
            case 0:
                SparseArray sparseArray = jq9Var.n;
                int size = sparseArray.size();
                for (int i = 0; i < size; i++) {
                    ((mq9) sparseArray.valueAt(i)).getClass();
                    mq9.a(null, null);
                }
                sparseArray.clear();
                return;
            default:
                pq9 pq9Var = jq9Var.r;
                if (pq9Var.H == jq9Var) {
                    pq9Var.p();
                    return;
                }
                return;
        }
    }
}

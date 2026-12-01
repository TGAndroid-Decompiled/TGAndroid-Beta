package defpackage;

import android.util.SparseArray;
public final class od9 implements Runnable {
    public final byte a;
    public final pd9 b;

    public od9(pd9 pd9Var, byte b) {
        this.a = b;
        this.b = pd9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pd9 pd9Var = this.b;
        switch (b) {
            case 0:
                SparseArray sparseArray = pd9Var.n;
                int size = sparseArray.size();
                for (int i = 0; i < size; i++) {
                    ((sd9) sparseArray.valueAt(i)).getClass();
                    sd9.a(null, null);
                }
                sparseArray.clear();
                return;
            default:
                vd9 vd9Var = pd9Var.r;
                if (vd9Var.E == pd9Var) {
                    vd9Var.p();
                    return;
                }
                return;
        }
    }
}

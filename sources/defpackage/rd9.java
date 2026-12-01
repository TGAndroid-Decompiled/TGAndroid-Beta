package defpackage;

import android.util.SparseArray;
public final class rd9 implements Runnable {
    public final byte a;
    public final sd9 b;

    public rd9(sd9 sd9Var, byte b) {
        this.a = b;
        this.b = sd9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sd9 sd9Var = this.b;
        switch (b) {
            case 0:
                SparseArray sparseArray = sd9Var.n;
                int size = sparseArray.size();
                for (int i = 0; i < size; i++) {
                    ((vd9) sparseArray.valueAt(i)).getClass();
                    vd9.a(null, null);
                }
                sparseArray.clear();
                return;
            default:
                yd9 yd9Var = sd9Var.r;
                if (yd9Var.E == sd9Var) {
                    yd9Var.p();
                    return;
                }
                return;
        }
    }
}

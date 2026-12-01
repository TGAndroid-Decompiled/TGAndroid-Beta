package defpackage;

import android.util.SparseArray;
public final class sd9 implements Runnable {
    public final byte a;
    public final td9 b;

    public sd9(td9 td9Var, byte b) {
        this.a = b;
        this.b = td9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        td9 td9Var = this.b;
        switch (b) {
            case 0:
                SparseArray sparseArray = td9Var.n;
                int size = sparseArray.size();
                for (int i = 0; i < size; i++) {
                    ((wd9) sparseArray.valueAt(i)).getClass();
                    wd9.a(null, null);
                }
                sparseArray.clear();
                return;
            default:
                zd9 zd9Var = td9Var.r;
                if (zd9Var.E == td9Var) {
                    zd9Var.p();
                    return;
                }
                return;
        }
    }
}

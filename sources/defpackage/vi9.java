package defpackage;

import android.util.SparseArray;
public final class vi9 implements Runnable {
    public final byte a;
    public final wi9 b;

    public vi9(wi9 wi9Var, byte b) {
        this.a = b;
        this.b = wi9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wi9 wi9Var = this.b;
        switch (b) {
            case 0:
                SparseArray sparseArray = wi9Var.n;
                int size = sparseArray.size();
                for (int i = 0; i < size; i++) {
                    ((zi9) sparseArray.valueAt(i)).getClass();
                    zi9.a(null, null);
                }
                sparseArray.clear();
                return;
            default:
                cj9 cj9Var = wi9Var.r;
                if (cj9Var.H == wi9Var) {
                    cj9Var.p();
                    return;
                }
                return;
        }
    }
}

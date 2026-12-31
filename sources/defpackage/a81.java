package defpackage;

import android.util.SparseArray;
public final class a81 {
    public long a;
    public int b;
    public long c;
    public final SparseArray d = new SparseArray();

    public a81(long j) {
        this.a = j;
    }

    public final void a(k81 k81Var, int i) {
        SparseArray sparseArray = this.d;
        b81 b81Var = (b81) sparseArray.get(i, null);
        if (b81Var == null) {
            b81Var = new b81();
            sparseArray.put(i, b81Var);
        }
        long j = k81Var.c;
        b81Var.a += j;
        this.c += j;
        this.b++;
        b81Var.b.add(k81Var);
    }

    public final void b(k81 k81Var) {
        b81 b81Var = (b81) this.d.get(k81Var.d, null);
        if (b81Var != null && b81Var.b.remove(k81Var)) {
            long j = b81Var.a;
            long j2 = k81Var.c;
            b81Var.a = j - j2;
            this.c -= j2;
            this.b--;
        }
    }
}

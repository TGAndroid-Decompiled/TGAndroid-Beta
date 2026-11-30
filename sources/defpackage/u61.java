package defpackage;

import android.util.SparseArray;
public final class u61 {
    public long a;
    public int b;
    public long c;
    public final SparseArray d = new SparseArray();

    public u61(long j) {
        this.a = j;
    }

    public final void a(d71 d71Var, int i) {
        SparseArray sparseArray = this.d;
        v61 v61Var = (v61) sparseArray.get(i, null);
        if (v61Var == null) {
            v61Var = new v61();
            sparseArray.put(i, v61Var);
        }
        long j = d71Var.c;
        v61Var.a += j;
        this.c += j;
        this.b++;
        v61Var.b.add(d71Var);
    }

    public final void b(d71 d71Var) {
        v61 v61Var = (v61) this.d.get(d71Var.d, null);
        if (v61Var != null && v61Var.b.remove(d71Var)) {
            long j = v61Var.a;
            long j2 = d71Var.c;
            v61Var.a = j - j2;
            this.c -= j2;
            this.b--;
        }
    }
}

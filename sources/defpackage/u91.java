package defpackage;

import android.util.SparseArray;
public final class u91 {
    public long a;
    public int b;
    public long c;
    public final SparseArray d = new SparseArray();

    public u91(long j) {
        this.a = j;
    }

    public final void a(ea1 ea1Var, int i) {
        SparseArray sparseArray = this.d;
        v91 v91Var = (v91) sparseArray.get(i, null);
        if (v91Var == null) {
            v91Var = new v91();
            sparseArray.put(i, v91Var);
        }
        long j = ea1Var.c;
        v91Var.a += j;
        this.c += j;
        this.b++;
        v91Var.b.add(ea1Var);
    }

    public final void b(ea1 ea1Var) {
        v91 v91Var = (v91) this.d.get(ea1Var.d, null);
        if (v91Var != null && v91Var.b.remove(ea1Var)) {
            long j = v91Var.a;
            long j2 = ea1Var.c;
            v91Var.a = j - j2;
            this.c -= j2;
            this.b--;
        }
    }
}

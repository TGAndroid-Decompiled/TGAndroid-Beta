package defpackage;

import android.util.SparseArray;
public final class l81 {
    public long a;
    public int b;
    public long c;
    public final SparseArray d = new SparseArray();

    public l81(long j) {
        this.a = j;
    }

    public final void a(v81 v81Var, int i) {
        SparseArray sparseArray = this.d;
        m81 m81Var = (m81) sparseArray.get(i, null);
        if (m81Var == null) {
            m81Var = new m81();
            sparseArray.put(i, m81Var);
        }
        long j = v81Var.c;
        m81Var.a += j;
        this.c += j;
        this.b++;
        m81Var.b.add(v81Var);
    }

    public final void b(v81 v81Var) {
        m81 m81Var = (m81) this.d.get(v81Var.d, null);
        if (m81Var != null && m81Var.b.remove(v81Var)) {
            long j = m81Var.a;
            long j2 = v81Var.c;
            m81Var.a = j - j2;
            this.c -= j2;
            this.b--;
        }
    }
}

package defpackage;

import android.util.SparseArray;
public final class t71 {
    public long a;
    public int b;
    public long c;
    public final SparseArray d = new SparseArray();

    public t71(long j) {
        this.a = j;
    }

    public final void a(c81 c81Var, int i) {
        SparseArray sparseArray = this.d;
        u71 u71Var = (u71) sparseArray.get(i, null);
        if (u71Var == null) {
            u71Var = new u71();
            sparseArray.put(i, u71Var);
        }
        long j = c81Var.c;
        u71Var.a += j;
        this.c += j;
        this.b++;
        u71Var.b.add(c81Var);
    }

    public final void b(c81 c81Var) {
        u71 u71Var = (u71) this.d.get(c81Var.d, null);
        if (u71Var != null && u71Var.b.remove(c81Var)) {
            long j = u71Var.a;
            long j2 = c81Var.c;
            u71Var.a = j - j2;
            this.c -= j2;
            this.b--;
        }
    }
}

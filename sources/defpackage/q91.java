package defpackage;

import android.util.SparseArray;
public final class q91 {
    public long a;
    public int b;
    public long c;
    public final SparseArray d = new SparseArray();

    public q91(long j) {
        this.a = j;
    }

    public final void a(aa1 aa1Var, int i) {
        SparseArray sparseArray = this.d;
        r91 r91Var = (r91) sparseArray.get(i, null);
        if (r91Var == null) {
            r91Var = new r91();
            sparseArray.put(i, r91Var);
        }
        long j = aa1Var.c;
        r91Var.a += j;
        this.c += j;
        this.b++;
        r91Var.b.add(aa1Var);
    }

    public final void b(aa1 aa1Var) {
        r91 r91Var = (r91) this.d.get(aa1Var.d, null);
        if (r91Var != null && r91Var.b.remove(aa1Var)) {
            long j = r91Var.a;
            long j2 = aa1Var.c;
            r91Var.a = j - j2;
            this.c -= j2;
            this.b--;
        }
    }
}

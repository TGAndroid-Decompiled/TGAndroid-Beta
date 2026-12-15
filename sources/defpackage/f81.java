package defpackage;

import android.util.SparseArray;
public final class f81 {
    public long a;
    public int b;
    public long c;
    public final SparseArray d = new SparseArray();

    public f81(long j) {
        this.a = j;
    }

    public final void a(o81 o81Var, int i) {
        SparseArray sparseArray = this.d;
        g81 g81Var = (g81) sparseArray.get(i, null);
        if (g81Var == null) {
            g81Var = new g81();
            sparseArray.put(i, g81Var);
        }
        long j = o81Var.c;
        g81Var.a += j;
        this.c += j;
        this.b++;
        g81Var.b.add(o81Var);
    }

    public final void b(o81 o81Var) {
        g81 g81Var = (g81) this.d.get(o81Var.d, null);
        if (g81Var != null && g81Var.b.remove(o81Var)) {
            long j = g81Var.a;
            long j2 = o81Var.c;
            g81Var.a = j - j2;
            this.c -= j2;
            this.b--;
        }
    }
}

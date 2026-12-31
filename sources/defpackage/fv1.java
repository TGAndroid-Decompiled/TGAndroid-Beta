package defpackage;
public final class fv1 {
    public jr1 a;
    public int b;
    public long c;
    public fac d;
    public int e;
    public boolean f;

    public final boolean a(z77 z77Var) {
        if (z77Var != null) {
            if (z77Var.j1() != this.b) {
                fac facVar = this.d;
                if (facVar == null || z77Var.k != facVar) {
                    if (this.c != 0 && z77Var.h1() == this.c) {
                        return true;
                    }
                    return false;
                }
                return true;
            }
            return true;
        }
        return false;
    }

    public final boolean b(int i, long j) {
        this.d = null;
        if (this.b == i && this.c == j) {
            return false;
        }
        this.b = i;
        this.c = j;
        if (i == 0) {
            this.f = false;
            return true;
        }
        return true;
    }

    public final void c(z77 z77Var) {
        b(z77Var.j1(), z77Var.h1());
        this.d = z77Var.k;
    }
}

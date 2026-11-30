package defpackage;
public final class lv1 {
    public yq1 a;
    public int b;
    public long c;
    public int d;
    public boolean e;

    public final boolean a(a77 a77Var) {
        if (a77Var != null) {
            if (a77Var.e1() != this.b) {
                if (this.c != 0 && a77Var.c1() == this.c) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final boolean b(int i, long j) {
        if (this.b == i && this.c == j) {
            return false;
        }
        this.b = i;
        this.c = j;
        if (i == 0) {
            this.e = false;
            return true;
        }
        return true;
    }
}

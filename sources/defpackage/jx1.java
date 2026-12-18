package defpackage;
public final class jx1 {
    public xs1 a;
    public int b;
    public long c;
    public int d;
    public boolean e;

    public final boolean a(ug7 ug7Var) {
        if (ug7Var != null) {
            if (ug7Var.f1() != this.b) {
                if (this.c != 0 && ug7Var.d1() == this.c) {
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

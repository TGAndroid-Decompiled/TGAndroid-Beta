package defpackage;
public final class jw1 {
    public yr1 a;
    public int b;
    public long c;
    public int d;
    public boolean e;

    public final boolean a(fc7 fc7Var) {
        if (fc7Var != null) {
            if (fc7Var.i1() != this.b) {
                if (this.c != 0 && fc7Var.g1() == this.c) {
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

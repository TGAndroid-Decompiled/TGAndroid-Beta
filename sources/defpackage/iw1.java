package defpackage;
public final class iw1 {
    public wr1 a;
    public int b;
    public long c;
    public int d;
    public boolean e;

    public final boolean a(s67 s67Var) {
        if (s67Var != null) {
            if (s67Var.e1() != this.b) {
                if (this.c != 0 && s67Var.c1() == this.c) {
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

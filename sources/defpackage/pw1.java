package defpackage;
public final class pw1 {
    public cs1 a;
    public int b;
    public long c;
    public int d;
    public boolean e;

    public final boolean a(k97 k97Var) {
        if (k97Var != null) {
            if (k97Var.f1() != this.b) {
                if (this.c != 0 && k97Var.d1() == this.c) {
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

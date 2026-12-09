package defpackage;
public final class tw1 {
    public hs1 a;
    public int b;
    public long c;
    public int d;
    public boolean e;

    public final boolean a(pa7 pa7Var) {
        if (pa7Var != null) {
            if (pa7Var.f1() != this.b) {
                if (this.c != 0 && pa7Var.d1() == this.c) {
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

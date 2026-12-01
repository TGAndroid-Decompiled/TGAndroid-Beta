package defpackage;
public final class ez0 {
    public final int a;
    public int b;
    public int c;
    public long d;
    public final boolean e;
    public final n28 f;
    public final n28 g;
    public int h;
    public int i;

    public ez0(n28 n28Var, n28 n28Var2, boolean z) {
        this.g = n28Var;
        this.f = n28Var2;
        this.e = z;
        n28Var2.N(12);
        this.a = n28Var2.E();
        n28Var.N(12);
        this.i = n28Var.E();
        rqe.a("first_chunk must be 1", n28Var.m() == 1);
        this.b = -1;
    }

    public final boolean a() {
        long C;
        int i;
        int i2 = this.b + 1;
        this.b = i2;
        if (i2 == this.a) {
            return false;
        }
        boolean z = this.e;
        n28 n28Var = this.f;
        if (z) {
            C = n28Var.G();
        } else {
            C = n28Var.C();
        }
        this.d = C;
        if (this.b == this.h) {
            n28 n28Var2 = this.g;
            this.c = n28Var2.E();
            n28Var2.O(4);
            int i3 = this.i - 1;
            this.i = i3;
            if (i3 > 0) {
                i = n28Var2.E() - 1;
            } else {
                i = -1;
            }
            this.h = i;
        }
        return true;
    }
}

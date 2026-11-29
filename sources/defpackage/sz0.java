package defpackage;
public final class sz0 {
    public final int a;
    public int b;
    public int c;
    public long d;
    public final boolean e;
    public final n08 f;
    public final n08 g;
    public int h;
    public int i;

    public sz0(n08 n08Var, n08 n08Var2, boolean z) {
        this.g = n08Var;
        this.f = n08Var2;
        this.e = z;
        n08Var2.N(12);
        this.a = n08Var2.E();
        n08Var.N(12);
        this.i = n08Var.E();
        zne.a("first_chunk must be 1", n08Var.m() == 1);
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
        n08 n08Var = this.f;
        if (z) {
            C = n08Var.G();
        } else {
            C = n08Var.C();
        }
        this.d = C;
        if (this.b == this.h) {
            n08 n08Var2 = this.g;
            this.c = n08Var2.E();
            n08Var2.O(4);
            int i3 = this.i - 1;
            this.i = i3;
            if (i3 > 0) {
                i = n08Var2.E() - 1;
            } else {
                i = -1;
            }
            this.h = i;
        }
        return true;
    }
}

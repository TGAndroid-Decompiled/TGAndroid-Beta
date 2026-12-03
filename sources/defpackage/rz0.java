package defpackage;
public final class rz0 {
    public final int a;
    public int b;
    public int c;
    public long d;
    public final boolean e;
    public final d38 f;
    public final d38 g;
    public int h;
    public int i;

    public rz0(d38 d38Var, d38 d38Var2, boolean z) {
        this.g = d38Var;
        this.f = d38Var2;
        this.e = z;
        d38Var2.N(12);
        this.a = d38Var2.E();
        d38Var.N(12);
        this.i = d38Var.E();
        pre.a("first_chunk must be 1", d38Var.m() == 1);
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
        d38 d38Var = this.f;
        if (z) {
            C = d38Var.G();
        } else {
            C = d38Var.C();
        }
        this.d = C;
        if (this.b == this.h) {
            d38 d38Var2 = this.g;
            this.c = d38Var2.E();
            d38Var2.O(4);
            int i3 = this.i - 1;
            this.i = i3;
            if (i3 > 0) {
                i = d38Var2.E() - 1;
            } else {
                i = -1;
            }
            this.h = i;
        }
        return true;
    }
}

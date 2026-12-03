package defpackage;
public final class qz0 {
    public final int a;
    public int b;
    public int c;
    public long d;
    public final boolean e;
    public final c38 f;
    public final c38 g;
    public int h;
    public int i;

    public qz0(c38 c38Var, c38 c38Var2, boolean z) {
        this.g = c38Var;
        this.f = c38Var2;
        this.e = z;
        c38Var2.N(12);
        this.a = c38Var2.E();
        c38Var.N(12);
        this.i = c38Var.E();
        pre.a("first_chunk must be 1", c38Var.m() == 1);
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
        c38 c38Var = this.f;
        if (z) {
            C = c38Var.G();
        } else {
            C = c38Var.C();
        }
        this.d = C;
        if (this.b == this.h) {
            c38 c38Var2 = this.g;
            this.c = c38Var2.E();
            c38Var2.O(4);
            int i3 = this.i - 1;
            this.i = i3;
            if (i3 > 0) {
                i = c38Var2.E() - 1;
            } else {
                i = -1;
            }
            this.h = i;
        }
        return true;
    }
}

package defpackage;
public final class i01 {
    public final int a;
    public int b;
    public int c;
    public long d;
    public final boolean e;
    public final z68 f;
    public final z68 g;
    public int h;
    public int i;

    public i01(z68 z68Var, z68 z68Var2, boolean z) {
        this.g = z68Var;
        this.f = z68Var2;
        this.e = z;
        z68Var2.N(12);
        this.a = z68Var2.E();
        z68Var.N(12);
        this.i = z68Var.E();
        pkh.a("first_chunk must be 1", z68Var.m() == 1);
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
        z68 z68Var = this.f;
        if (z) {
            C = z68Var.G();
        } else {
            C = z68Var.C();
        }
        this.d = C;
        if (this.b == this.h) {
            z68 z68Var2 = this.g;
            this.c = z68Var2.E();
            z68Var2.O(4);
            int i3 = this.i - 1;
            this.i = i3;
            if (i3 > 0) {
                i = z68Var2.E() - 1;
            } else {
                i = -1;
            }
            this.h = i;
        }
        return true;
    }
}

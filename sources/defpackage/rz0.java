package defpackage;
public final class rz0 {
    public final int a;
    public int b;
    public int c;
    public long d;
    public final boolean e;
    public final l48 f;
    public final l48 g;
    public int h;
    public int i;

    public rz0(l48 l48Var, l48 l48Var2, boolean z) {
        this.g = l48Var;
        this.f = l48Var2;
        this.e = z;
        l48Var2.N(12);
        this.a = l48Var2.E();
        l48Var.N(12);
        this.i = l48Var.E();
        fte.a("first_chunk must be 1", l48Var.m() == 1);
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
        l48 l48Var = this.f;
        if (z) {
            C = l48Var.G();
        } else {
            C = l48Var.C();
        }
        this.d = C;
        if (this.b == this.h) {
            l48 l48Var2 = this.g;
            this.c = l48Var2.E();
            l48Var2.O(4);
            int i3 = this.i - 1;
            this.i = i3;
            if (i3 > 0) {
                i = l48Var2.E() - 1;
            } else {
                i = -1;
            }
            this.h = i;
        }
        return true;
    }
}

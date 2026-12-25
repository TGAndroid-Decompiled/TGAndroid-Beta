package defpackage;
public final class o11 {
    public final int a;
    public int b;
    public int c;
    public long d;
    public final boolean e;
    public final yd8 f;
    public final yd8 g;
    public int h;
    public int i;

    public o11(yd8 yd8Var, yd8 yd8Var2, boolean z) {
        this.g = yd8Var;
        this.f = yd8Var2;
        this.e = z;
        yd8Var2.N(12);
        this.a = yd8Var2.E();
        yd8Var.N(12);
        this.i = yd8Var.E();
        p8f.a("first_chunk must be 1", yd8Var.m() == 1);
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
        yd8 yd8Var = this.f;
        if (z) {
            C = yd8Var.G();
        } else {
            C = yd8Var.C();
        }
        this.d = C;
        if (this.b == this.h) {
            yd8 yd8Var2 = this.g;
            this.c = yd8Var2.E();
            yd8Var2.O(4);
            int i3 = this.i - 1;
            this.i = i3;
            if (i3 > 0) {
                i = yd8Var2.E() - 1;
            } else {
                i = -1;
            }
            this.h = i;
        }
        return true;
    }
}

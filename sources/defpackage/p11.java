package defpackage;
public final class p11 {
    public final int a;
    public int b;
    public int c;
    public long d;
    public final boolean e;
    public final ye8 f;
    public final ye8 g;
    public int h;
    public int i;

    public p11(ye8 ye8Var, ye8 ye8Var2, boolean z) {
        this.g = ye8Var;
        this.f = ye8Var2;
        this.e = z;
        ye8Var2.N(12);
        this.a = ye8Var2.E();
        ye8Var.N(12);
        this.i = ye8Var.E();
        u9f.a("first_chunk must be 1", ye8Var.m() == 1);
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
        ye8 ye8Var = this.f;
        if (z) {
            C = ye8Var.G();
        } else {
            C = ye8Var.C();
        }
        this.d = C;
        if (this.b == this.h) {
            ye8 ye8Var2 = this.g;
            this.c = ye8Var2.E();
            ye8Var2.O(4);
            int i3 = this.i - 1;
            this.i = i3;
            if (i3 > 0) {
                i = ye8Var2.E() - 1;
            } else {
                i = -1;
            }
            this.h = i;
        }
        return true;
    }
}

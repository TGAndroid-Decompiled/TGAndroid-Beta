package defpackage;
public final class b01 {
    public final int a;
    public int b;
    public int c;
    public long d;
    public final boolean e;
    public final s68 f;
    public final s68 g;
    public int h;
    public int i;

    public b01(s68 s68Var, s68 s68Var2, boolean z) {
        this.g = s68Var;
        this.f = s68Var2;
        this.e = z;
        s68Var2.N(12);
        this.a = s68Var2.E();
        s68Var.N(12);
        this.i = s68Var.E();
        dwe.a("first_chunk must be 1", s68Var.m() == 1);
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
        s68 s68Var = this.f;
        if (z) {
            C = s68Var.G();
        } else {
            C = s68Var.C();
        }
        this.d = C;
        if (this.b == this.h) {
            s68 s68Var2 = this.g;
            this.c = s68Var2.E();
            s68Var2.O(4);
            int i3 = this.i - 1;
            this.i = i3;
            if (i3 > 0) {
                i = s68Var2.E() - 1;
            } else {
                i = -1;
            }
            this.h = i;
        }
        return true;
    }
}

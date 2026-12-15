package defpackage;
public final class b01 {
    public final int a;
    public int b;
    public int c;
    public long d;
    public final boolean e;
    public final p68 f;
    public final p68 g;
    public int h;
    public int i;

    public b01(p68 p68Var, p68 p68Var2, boolean z) {
        this.g = p68Var;
        this.f = p68Var2;
        this.e = z;
        p68Var2.N(12);
        this.a = p68Var2.E();
        p68Var.N(12);
        this.i = p68Var.E();
        tve.a("first_chunk must be 1", p68Var.m() == 1);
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
        p68 p68Var = this.f;
        if (z) {
            C = p68Var.G();
        } else {
            C = p68Var.C();
        }
        this.d = C;
        if (this.b == this.h) {
            p68 p68Var2 = this.g;
            this.c = p68Var2.E();
            p68Var2.O(4);
            int i3 = this.i - 1;
            this.i = i3;
            if (i3 > 0) {
                i = p68Var2.E() - 1;
            } else {
                i = -1;
            }
            this.h = i;
        }
        return true;
    }
}

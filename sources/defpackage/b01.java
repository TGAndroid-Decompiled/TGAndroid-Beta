package defpackage;
public final class b01 {
    public final int a;
    public int b;
    public int c;
    public long d;
    public final boolean e;
    public final t68 f;
    public final t68 g;
    public int h;
    public int i;

    public b01(t68 t68Var, t68 t68Var2, boolean z) {
        this.g = t68Var;
        this.f = t68Var2;
        this.e = z;
        t68Var2.N(12);
        this.a = t68Var2.E();
        t68Var.N(12);
        this.i = t68Var.E();
        fwe.a("first_chunk must be 1", t68Var.m() == 1);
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
        t68 t68Var = this.f;
        if (z) {
            C = t68Var.G();
        } else {
            C = t68Var.C();
        }
        this.d = C;
        if (this.b == this.h) {
            t68 t68Var2 = this.g;
            this.c = t68Var2.E();
            t68Var2.O(4);
            int i3 = this.i - 1;
            this.i = i3;
            if (i3 > 0) {
                i = t68Var2.E() - 1;
            } else {
                i = -1;
            }
            this.h = i;
        }
        return true;
    }
}

package defpackage;
public final class b01 {
    public final int a;
    public int b;
    public int c;
    public long d;
    public final boolean e;
    public final v68 f;
    public final v68 g;
    public int h;
    public int i;

    public b01(v68 v68Var, v68 v68Var2, boolean z) {
        this.g = v68Var;
        this.f = v68Var2;
        this.e = z;
        v68Var2.N(12);
        this.a = v68Var2.E();
        v68Var.N(12);
        this.i = v68Var.E();
        hwe.a("first_chunk must be 1", v68Var.m() == 1);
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
        v68 v68Var = this.f;
        if (z) {
            C = v68Var.G();
        } else {
            C = v68Var.C();
        }
        this.d = C;
        if (this.b == this.h) {
            v68 v68Var2 = this.g;
            this.c = v68Var2.E();
            v68Var2.O(4);
            int i3 = this.i - 1;
            this.i = i3;
            if (i3 > 0) {
                i = v68Var2.E() - 1;
            } else {
                i = -1;
            }
            this.h = i;
        }
        return true;
    }
}

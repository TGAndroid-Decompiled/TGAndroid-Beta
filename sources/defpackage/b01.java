package defpackage;
public final class b01 {
    public final int a;
    public int b;
    public int c;
    public long d;
    public final boolean e;
    public final z58 f;
    public final z58 g;
    public int h;
    public int i;

    public b01(z58 z58Var, z58 z58Var2, boolean z) {
        this.g = z58Var;
        this.f = z58Var2;
        this.e = z;
        z58Var2.N(12);
        this.a = z58Var2.E();
        z58Var.N(12);
        this.i = z58Var.E();
        due.a("first_chunk must be 1", z58Var.m() == 1);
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
        z58 z58Var = this.f;
        if (z) {
            C = z58Var.G();
        } else {
            C = z58Var.C();
        }
        this.d = C;
        if (this.b == this.h) {
            z58 z58Var2 = this.g;
            this.c = z58Var2.E();
            z58Var2.O(4);
            int i3 = this.i - 1;
            this.i = i3;
            if (i3 > 0) {
                i = z58Var2.E() - 1;
            } else {
                i = -1;
            }
            this.h = i;
        }
        return true;
    }
}

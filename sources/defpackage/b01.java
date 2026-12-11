package defpackage;
public final class b01 {
    public final int a;
    public int b;
    public int c;
    public long d;
    public final boolean e;
    public final o58 f;
    public final o58 g;
    public int h;
    public int i;

    public b01(o58 o58Var, o58 o58Var2, boolean z) {
        this.g = o58Var;
        this.f = o58Var2;
        this.e = z;
        o58Var2.N(12);
        this.a = o58Var2.E();
        o58Var.N(12);
        this.i = o58Var.E();
        vte.a("first_chunk must be 1", o58Var.m() == 1);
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
        o58 o58Var = this.f;
        if (z) {
            C = o58Var.G();
        } else {
            C = o58Var.C();
        }
        this.d = C;
        if (this.b == this.h) {
            o58 o58Var2 = this.g;
            this.c = o58Var2.E();
            o58Var2.O(4);
            int i3 = this.i - 1;
            this.i = i3;
            if (i3 > 0) {
                i = o58Var2.E() - 1;
            } else {
                i = -1;
            }
            this.h = i;
        }
        return true;
    }
}

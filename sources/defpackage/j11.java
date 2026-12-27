package defpackage;
public final class j11 {
    public final int a;
    public int b;
    public int c;
    public long d;
    public final boolean e;
    public final te8 f;
    public final te8 g;
    public int h;
    public int i;

    public j11(te8 te8Var, te8 te8Var2, boolean z) {
        this.g = te8Var;
        this.f = te8Var2;
        this.e = z;
        te8Var2.N(12);
        this.a = te8Var2.E();
        te8Var.N(12);
        this.i = te8Var.E();
        etg.a("first_chunk must be 1", te8Var.m() == 1);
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
        te8 te8Var = this.f;
        if (z) {
            C = te8Var.G();
        } else {
            C = te8Var.C();
        }
        this.d = C;
        if (this.b == this.h) {
            te8 te8Var2 = this.g;
            this.c = te8Var2.E();
            te8Var2.O(4);
            int i3 = this.i - 1;
            this.i = i3;
            if (i3 > 0) {
                i = te8Var2.E() - 1;
            } else {
                i = -1;
            }
            this.h = i;
        }
        return true;
    }
}

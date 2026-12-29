package defpackage;
public final class i01 {
    public final int a;
    public int b;
    public int c;
    public long d;
    public final boolean e;
    public final r88 f;
    public final r88 g;
    public int h;
    public int i;

    public i01(r88 r88Var, r88 r88Var2, boolean z) {
        this.g = r88Var;
        this.f = r88Var2;
        this.e = z;
        r88Var2.N(12);
        this.a = r88Var2.E();
        r88Var.N(12);
        this.i = r88Var.E();
        eoh.a("first_chunk must be 1", r88Var.m() == 1);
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
        r88 r88Var = this.f;
        if (z) {
            C = r88Var.G();
        } else {
            C = r88Var.C();
        }
        this.d = C;
        if (this.b == this.h) {
            r88 r88Var2 = this.g;
            this.c = r88Var2.E();
            r88Var2.O(4);
            int i3 = this.i - 1;
            this.i = i3;
            if (i3 > 0) {
                i = r88Var2.E() - 1;
            } else {
                i = -1;
            }
            this.h = i;
        }
        return true;
    }
}

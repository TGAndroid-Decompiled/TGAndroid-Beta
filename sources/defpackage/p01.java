package defpackage;
public final class p01 {
    public final int a;
    public int b;
    public int c;
    public long d;
    public final boolean e;
    public final jd8 f;
    public final jd8 g;
    public int h;
    public int i;

    public p01(jd8 jd8Var, jd8 jd8Var2, boolean z) {
        this.g = jd8Var;
        this.f = jd8Var2;
        this.e = z;
        jd8Var2.N(12);
        this.a = jd8Var2.E();
        jd8Var.N(12);
        this.i = jd8Var.E();
        h7f.a("first_chunk must be 1", jd8Var.m() == 1);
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
        jd8 jd8Var = this.f;
        if (z) {
            C = jd8Var.G();
        } else {
            C = jd8Var.C();
        }
        this.d = C;
        if (this.b == this.h) {
            jd8 jd8Var2 = this.g;
            this.c = jd8Var2.E();
            jd8Var2.O(4);
            int i3 = this.i - 1;
            this.i = i3;
            if (i3 > 0) {
                i = jd8Var2.E() - 1;
            } else {
                i = -1;
            }
            this.h = i;
        }
        return true;
    }
}

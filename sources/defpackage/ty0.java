package defpackage;
public final class ty0 {
    public final int a;
    public int b;
    public int c;
    public long d;
    public final boolean e;
    public final i18 f;
    public final i18 g;
    public int h;
    public int i;

    public ty0(i18 i18Var, i18 i18Var2, boolean z) {
        this.g = i18Var;
        this.f = i18Var2;
        this.e = z;
        i18Var2.N(12);
        this.a = i18Var2.E();
        i18Var.N(12);
        this.i = i18Var.E();
        kpe.a("first_chunk must be 1", i18Var.m() == 1);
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
        i18 i18Var = this.f;
        if (z) {
            C = i18Var.G();
        } else {
            C = i18Var.C();
        }
        this.d = C;
        if (this.b == this.h) {
            i18 i18Var2 = this.g;
            this.c = i18Var2.E();
            i18Var2.O(4);
            int i3 = this.i - 1;
            this.i = i3;
            if (i3 > 0) {
                i = i18Var2.E() - 1;
            } else {
                i = -1;
            }
            this.h = i;
        }
        return true;
    }
}

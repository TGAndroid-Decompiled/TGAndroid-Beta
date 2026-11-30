package defpackage;
public final class ty0 {
    public final int a;
    public int b;
    public int c;
    public long d;
    public final boolean e;
    public final b08 f;
    public final b08 g;
    public int h;
    public int i;

    public ty0(b08 b08Var, b08 b08Var2, boolean z) {
        this.g = b08Var;
        this.f = b08Var2;
        this.e = z;
        b08Var2.N(12);
        this.a = b08Var2.E();
        b08Var.N(12);
        this.i = b08Var.E();
        mne.a("first_chunk must be 1", b08Var.m() == 1);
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
        b08 b08Var = this.f;
        if (z) {
            C = b08Var.G();
        } else {
            C = b08Var.C();
        }
        this.d = C;
        if (this.b == this.h) {
            b08 b08Var2 = this.g;
            this.c = b08Var2.E();
            b08Var2.O(4);
            int i3 = this.i - 1;
            this.i = i3;
            if (i3 > 0) {
                i = b08Var2.E() - 1;
            } else {
                i = -1;
            }
            this.h = i;
        }
        return true;
    }
}

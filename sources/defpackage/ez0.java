package defpackage;
public final class ez0 {
    public final int a;
    public int b;
    public int c;
    public long d;
    public final boolean e;
    public final j28 f;
    public final j28 g;
    public int h;
    public int i;

    public ez0(j28 j28Var, j28 j28Var2, boolean z) {
        this.g = j28Var;
        this.f = j28Var2;
        this.e = z;
        j28Var2.N(12);
        this.a = j28Var2.E();
        j28Var.N(12);
        this.i = j28Var.E();
        nqe.a("first_chunk must be 1", j28Var.m() == 1);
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
        j28 j28Var = this.f;
        if (z) {
            C = j28Var.G();
        } else {
            C = j28Var.C();
        }
        this.d = C;
        if (this.b == this.h) {
            j28 j28Var2 = this.g;
            this.c = j28Var2.E();
            j28Var2.O(4);
            int i3 = this.i - 1;
            this.i = i3;
            if (i3 > 0) {
                i = j28Var2.E() - 1;
            } else {
                i = -1;
            }
            this.h = i;
        }
        return true;
    }
}

package defpackage;
public final class ez0 {
    public final int a;
    public int b;
    public int c;
    public long d;
    public final boolean e;
    public final m28 f;
    public final m28 g;
    public int h;
    public int i;

    public ez0(m28 m28Var, m28 m28Var2, boolean z) {
        this.g = m28Var;
        this.f = m28Var2;
        this.e = z;
        m28Var2.N(12);
        this.a = m28Var2.E();
        m28Var.N(12);
        this.i = m28Var.E();
        qqe.a("first_chunk must be 1", m28Var.m() == 1);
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
        m28 m28Var = this.f;
        if (z) {
            C = m28Var.G();
        } else {
            C = m28Var.C();
        }
        this.d = C;
        if (this.b == this.h) {
            m28 m28Var2 = this.g;
            this.c = m28Var2.E();
            m28Var2.O(4);
            int i3 = this.i - 1;
            this.i = i3;
            if (i3 > 0) {
                i = m28Var2.E() - 1;
            } else {
                i = -1;
            }
            this.h = i;
        }
        return true;
    }
}

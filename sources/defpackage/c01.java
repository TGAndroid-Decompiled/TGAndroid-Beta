package defpackage;
public final class c01 implements zz0 {
    public final m88 a;
    public final int b;
    public final int c;
    public int d;
    public short e;

    public c01(np7 np7Var) {
        m88 m88Var = np7Var.e;
        this.a = m88Var;
        m88Var.N(12);
        this.c = m88Var.E() & 255;
        this.b = m88Var.E();
    }

    @Override
    public final int a() {
        return -1;
    }

    @Override
    public final int b() {
        return this.b;
    }

    @Override
    public final int c() {
        m88 m88Var = this.a;
        int i = this.c;
        if (i == 8) {
            return m88Var.A();
        }
        if (i == 16) {
            return m88Var.H();
        }
        int i2 = this.d;
        this.d = i2 + 1;
        if (i2 % 2 == 0) {
            ?? A = m88Var.A();
            this.e = A;
            return (A & 240) >> 4;
        }
        return this.e & 15;
    }
}

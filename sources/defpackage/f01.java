package defpackage;
public final class f01 implements d01 {
    public final t68 a;
    public final int b;
    public final int c;
    public int d;
    public short e;

    public f01(jo7 jo7Var) {
        t68 t68Var = jo7Var.e;
        this.a = t68Var;
        t68Var.N(12);
        this.c = t68Var.E() & 255;
        this.b = t68Var.E();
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
        t68 t68Var = this.a;
        int i = this.c;
        if (i == 8) {
            return t68Var.A();
        }
        if (i == 16) {
            return t68Var.H();
        }
        int i2 = this.d;
        this.d = i2 + 1;
        if (i2 % 2 == 0) {
            ?? A = t68Var.A();
            this.e = A;
            return (A & 240) >> 4;
        }
        return this.e & 15;
    }
}

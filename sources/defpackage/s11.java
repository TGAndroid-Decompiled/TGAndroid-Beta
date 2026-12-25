package defpackage;
public final class s11 implements q11 {
    public final yd8 a;
    public final int b;
    public final int c;
    public int d;
    public short e;

    public s11(av7 av7Var) {
        yd8 yd8Var = av7Var.e;
        this.a = yd8Var;
        yd8Var.N(12);
        this.c = yd8Var.E() & 255;
        this.b = yd8Var.E();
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
        yd8 yd8Var = this.a;
        int i = this.c;
        if (i == 8) {
            return yd8Var.A();
        }
        if (i == 16) {
            return yd8Var.H();
        }
        int i2 = this.d;
        this.d = i2 + 1;
        if (i2 % 2 == 0) {
            ?? A = yd8Var.A();
            this.e = A;
            return (A & 240) >> 4;
        }
        return this.e & 15;
    }
}

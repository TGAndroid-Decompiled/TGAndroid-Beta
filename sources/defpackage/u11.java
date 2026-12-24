package defpackage;
public final class u11 implements r11 {
    public final ye8 a;
    public final int b;
    public final int c;
    public int d;
    public short e;

    public u11(ov7 ov7Var) {
        ye8 ye8Var = ov7Var.e;
        this.a = ye8Var;
        ye8Var.N(12);
        this.c = ye8Var.E() & 255;
        this.b = ye8Var.E();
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
        ye8 ye8Var = this.a;
        int i = this.c;
        if (i == 8) {
            return ye8Var.A();
        }
        if (i == 16) {
            return ye8Var.H();
        }
        int i2 = this.d;
        this.d = i2 + 1;
        if (i2 % 2 == 0) {
            ?? A = ye8Var.A();
            this.e = A;
            return (A & 240) >> 4;
        }
        return this.e & 15;
    }
}

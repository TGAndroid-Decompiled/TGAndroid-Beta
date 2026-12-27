package defpackage;
public final class o11 implements l11 {
    public final te8 a;
    public final int b;
    public final int c;
    public int d;
    public short e;

    public o11(kv7 kv7Var) {
        te8 te8Var = kv7Var.e;
        this.a = te8Var;
        te8Var.N(12);
        this.c = te8Var.E() & 255;
        this.b = te8Var.E();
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
        te8 te8Var = this.a;
        int i = this.c;
        if (i == 8) {
            return te8Var.A();
        }
        if (i == 16) {
            return te8Var.H();
        }
        int i2 = this.d;
        this.d = i2 + 1;
        if (i2 % 2 == 0) {
            ?? A = te8Var.A();
            this.e = A;
            return (A & 240) >> 4;
        }
        return this.e & 15;
    }
}

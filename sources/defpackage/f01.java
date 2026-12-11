package defpackage;
public final class f01 implements d01 {
    public final o58 a;
    public final int b;
    public final int c;
    public int d;
    public short e;

    public f01(in7 in7Var) {
        o58 o58Var = in7Var.e;
        this.a = o58Var;
        o58Var.N(12);
        this.c = o58Var.E() & 255;
        this.b = o58Var.E();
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
        o58 o58Var = this.a;
        int i = this.c;
        if (i == 8) {
            return o58Var.A();
        }
        if (i == 16) {
            return o58Var.H();
        }
        int i2 = this.d;
        this.d = i2 + 1;
        if (i2 % 2 == 0) {
            ?? A = o58Var.A();
            this.e = A;
            return (A & 240) >> 4;
        }
        return this.e & 15;
    }
}

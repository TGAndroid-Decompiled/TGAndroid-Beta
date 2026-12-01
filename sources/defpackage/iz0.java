package defpackage;
public final class iz0 implements gz0 {
    public final n28 a;
    public final int b;
    public final int c;
    public int d;
    public short e;

    public iz0(il7 il7Var) {
        n28 n28Var = il7Var.e;
        this.a = n28Var;
        n28Var.N(12);
        this.c = n28Var.E() & 255;
        this.b = n28Var.E();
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
        n28 n28Var = this.a;
        int i = this.c;
        if (i == 8) {
            return n28Var.A();
        }
        if (i == 16) {
            return n28Var.H();
        }
        int i2 = this.d;
        this.d = i2 + 1;
        if (i2 % 2 == 0) {
            ?? A = n28Var.A();
            this.e = A;
            return (A & 240) >> 4;
        }
        return this.e & 15;
    }
}

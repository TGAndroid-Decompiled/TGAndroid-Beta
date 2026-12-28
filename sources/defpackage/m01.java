package defpackage;
public final class m01 implements k01 {
    public final z68 a;
    public final int b;
    public final int c;
    public int d;
    public short e;

    public m01(ho7 ho7Var) {
        z68 z68Var = ho7Var.e;
        this.a = z68Var;
        z68Var.N(12);
        this.c = z68Var.E() & 255;
        this.b = z68Var.E();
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
        z68 z68Var = this.a;
        int i = this.c;
        if (i == 8) {
            return z68Var.A();
        }
        if (i == 16) {
            return z68Var.H();
        }
        int i2 = this.d;
        this.d = i2 + 1;
        if (i2 % 2 == 0) {
            ?? A = z68Var.A();
            this.e = A;
            return (A & 240) >> 4;
        }
        return this.e & 15;
    }
}

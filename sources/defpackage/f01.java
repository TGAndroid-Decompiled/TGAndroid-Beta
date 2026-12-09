package defpackage;
public final class f01 implements d01 {
    public final z58 a;
    public final int b;
    public final int c;
    public int d;
    public short e;

    public f01(vn7 vn7Var) {
        z58 z58Var = vn7Var.e;
        this.a = z58Var;
        z58Var.N(12);
        this.c = z58Var.E() & 255;
        this.b = z58Var.E();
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
        z58 z58Var = this.a;
        int i = this.c;
        if (i == 8) {
            return z58Var.A();
        }
        if (i == 16) {
            return z58Var.H();
        }
        int i2 = this.d;
        this.d = i2 + 1;
        if (i2 % 2 == 0) {
            ?? A = z58Var.A();
            this.e = A;
            return (A & 240) >> 4;
        }
        return this.e & 15;
    }
}

package defpackage;
public final class f01 implements d01 {
    public final s68 a;
    public final int b;
    public final int c;
    public int d;
    public short e;

    public f01(io7 io7Var) {
        s68 s68Var = io7Var.e;
        this.a = s68Var;
        s68Var.N(12);
        this.c = s68Var.E() & 255;
        this.b = s68Var.E();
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
        s68 s68Var = this.a;
        int i = this.c;
        if (i == 8) {
            return s68Var.A();
        }
        if (i == 16) {
            return s68Var.H();
        }
        int i2 = this.d;
        this.d = i2 + 1;
        if (i2 % 2 == 0) {
            ?? A = s68Var.A();
            this.e = A;
            return (A & 240) >> 4;
        }
        return this.e & 15;
    }
}

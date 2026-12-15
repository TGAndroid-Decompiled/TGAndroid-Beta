package defpackage;
public final class f01 implements d01 {
    public final p68 a;
    public final int b;
    public final int c;
    public int d;
    public short e;

    public f01(fo7 fo7Var) {
        p68 p68Var = fo7Var.e;
        this.a = p68Var;
        p68Var.N(12);
        this.c = p68Var.E() & 255;
        this.b = p68Var.E();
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
        p68 p68Var = this.a;
        int i = this.c;
        if (i == 8) {
            return p68Var.A();
        }
        if (i == 16) {
            return p68Var.H();
        }
        int i2 = this.d;
        this.d = i2 + 1;
        if (i2 % 2 == 0) {
            ?? A = p68Var.A();
            this.e = A;
            return (A & 240) >> 4;
        }
        return this.e & 15;
    }
}

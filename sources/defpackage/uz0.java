package defpackage;
public final class uz0 implements sz0 {
    public final d38 a;
    public final int b;
    public final int c;
    public int d;
    public short e;

    public uz0(yl7 yl7Var) {
        d38 d38Var = yl7Var.e;
        this.a = d38Var;
        d38Var.N(12);
        this.c = d38Var.E() & 255;
        this.b = d38Var.E();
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
        d38 d38Var = this.a;
        int i = this.c;
        if (i == 8) {
            return d38Var.A();
        }
        if (i == 16) {
            return d38Var.H();
        }
        int i2 = this.d;
        this.d = i2 + 1;
        if (i2 % 2 == 0) {
            ?? A = d38Var.A();
            this.e = A;
            return (A & 240) >> 4;
        }
        return this.e & 15;
    }
}

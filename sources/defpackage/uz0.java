package defpackage;
public final class uz0 implements sz0 {
    public final c38 a;
    public final int b;
    public final int c;
    public int d;
    public short e;

    public uz0(xl7 xl7Var) {
        c38 c38Var = xl7Var.e;
        this.a = c38Var;
        c38Var.N(12);
        this.c = c38Var.E() & 255;
        this.b = c38Var.E();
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
        c38 c38Var = this.a;
        int i = this.c;
        if (i == 8) {
            return c38Var.A();
        }
        if (i == 16) {
            return c38Var.H();
        }
        int i2 = this.d;
        this.d = i2 + 1;
        if (i2 % 2 == 0) {
            ?? A = c38Var.A();
            this.e = A;
            return (A & 240) >> 4;
        }
        return this.e & 15;
    }
}

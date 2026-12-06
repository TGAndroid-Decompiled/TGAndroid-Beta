package defpackage;
public final class a01 implements yz0 {
    public final r48 a;
    public final int b;
    public final int c;
    public int d;
    public short e;

    public a01(pm7 pm7Var) {
        r48 r48Var = pm7Var.e;
        this.a = r48Var;
        r48Var.N(12);
        this.c = r48Var.E() & 255;
        this.b = r48Var.E();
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
        r48 r48Var = this.a;
        int i = this.c;
        if (i == 8) {
            return r48Var.A();
        }
        if (i == 16) {
            return r48Var.H();
        }
        int i2 = this.d;
        this.d = i2 + 1;
        if (i2 % 2 == 0) {
            ?? A = r48Var.A();
            this.e = A;
            return (A & 240) >> 4;
        }
        return this.e & 15;
    }
}

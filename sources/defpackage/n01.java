package defpackage;
public final class n01 implements k01 {
    public final r88 a;
    public final int b;
    public final int c;
    public int d;
    public short e;

    public n01(mp7 mp7Var) {
        r88 r88Var = mp7Var.e;
        this.a = r88Var;
        r88Var.N(12);
        this.c = r88Var.E() & 255;
        this.b = r88Var.E();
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
        r88 r88Var = this.a;
        int i = this.c;
        if (i == 8) {
            return r88Var.A();
        }
        if (i == 16) {
            return r88Var.H();
        }
        int i2 = this.d;
        this.d = i2 + 1;
        if (i2 % 2 == 0) {
            ?? A = r88Var.A();
            this.e = A;
            return (A & 240) >> 4;
        }
        return this.e & 15;
    }
}

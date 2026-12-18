package defpackage;
public final class u01 implements r01 {
    public final jd8 a;
    public final int b;
    public final int c;
    public int d;
    public short e;

    public u01(cu7 cu7Var) {
        jd8 jd8Var = cu7Var.e;
        this.a = jd8Var;
        jd8Var.N(12);
        this.c = jd8Var.E() & 255;
        this.b = jd8Var.E();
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
        jd8 jd8Var = this.a;
        int i = this.c;
        if (i == 8) {
            return jd8Var.A();
        }
        if (i == 16) {
            return jd8Var.H();
        }
        int i2 = this.d;
        this.d = i2 + 1;
        if (i2 % 2 == 0) {
            ?? A = jd8Var.A();
            this.e = A;
            return (A & 240) >> 4;
        }
        return this.e & 15;
    }
}

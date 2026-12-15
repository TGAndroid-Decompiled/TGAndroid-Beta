package defpackage;
public final class f01 implements d01 {
    public final v68 a;
    public final int b;
    public final int c;
    public int d;
    public short e;

    public f01(lo7 lo7Var) {
        v68 v68Var = lo7Var.e;
        this.a = v68Var;
        v68Var.N(12);
        this.c = v68Var.E() & 255;
        this.b = v68Var.E();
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
        v68 v68Var = this.a;
        int i = this.c;
        if (i == 8) {
            return v68Var.A();
        }
        if (i == 16) {
            return v68Var.H();
        }
        int i2 = this.d;
        this.d = i2 + 1;
        if (i2 % 2 == 0) {
            ?? A = v68Var.A();
            this.e = A;
            return (A & 240) >> 4;
        }
        return this.e & 15;
    }
}

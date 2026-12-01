package defpackage;
public final class iz0 implements gz0 {
    public final j28 a;
    public final int b;
    public final int c;
    public int d;
    public short e;

    public iz0(hl7 hl7Var) {
        j28 j28Var = hl7Var.e;
        this.a = j28Var;
        j28Var.N(12);
        this.c = j28Var.E() & 255;
        this.b = j28Var.E();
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
        j28 j28Var = this.a;
        int i = this.c;
        if (i == 8) {
            return j28Var.A();
        }
        if (i == 16) {
            return j28Var.H();
        }
        int i2 = this.d;
        this.d = i2 + 1;
        if (i2 % 2 == 0) {
            ?? A = j28Var.A();
            this.e = A;
            return (A & 240) >> 4;
        }
        return this.e & 15;
    }
}

package defpackage;
public final class op2 {
    public final pp2 a;
    public final int b;
    public final int c;

    public op2(pp2 pp2Var, int i, int i2) {
        this.a = pp2Var;
        this.b = i;
        this.c = i2;
    }

    public final float a(float f) {
        return (f / this.a.d[this.c]) * this.b;
    }

    public final float b(float f) {
        return (f / this.a.d[this.c]) * (this.b + 1);
    }
}

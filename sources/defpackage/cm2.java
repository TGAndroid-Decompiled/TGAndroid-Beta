package defpackage;
public final class cm2 {
    public final dm2 a;
    public final int b;
    public final int c;

    public cm2(dm2 dm2Var, int i, int i2) {
        this.a = dm2Var;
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

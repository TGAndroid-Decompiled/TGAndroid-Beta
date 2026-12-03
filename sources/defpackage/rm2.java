package defpackage;
public final class rm2 {
    public final sm2 a;
    public final int b;
    public final int c;

    public rm2(sm2 sm2Var, int i, int i2) {
        this.a = sm2Var;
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

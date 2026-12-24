package defpackage;
public final class jn2 {
    public final kn2 a;
    public final int b;
    public final int c;

    public jn2(kn2 kn2Var, int i, int i2) {
        this.a = kn2Var;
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

package defpackage;
public final class gm2 {
    public final hm2 a;
    public final int b;
    public final int c;

    public gm2(hm2 hm2Var, int i, int i2) {
        this.a = hm2Var;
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

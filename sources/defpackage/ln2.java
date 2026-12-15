package defpackage;
public final class ln2 {
    public final mn2 a;
    public final int b;
    public final int c;

    public ln2(mn2 mn2Var, int i, int i2) {
        this.a = mn2Var;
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

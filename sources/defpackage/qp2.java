package defpackage;
public final class qp2 {
    public final rp2 a;
    public final int b;
    public final int c;

    public qp2(rp2 rp2Var, int i, int i2) {
        this.a = rp2Var;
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

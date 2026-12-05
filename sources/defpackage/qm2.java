package defpackage;
public final class qm2 {
    public final rm2 a;
    public final int b;
    public final int c;

    public qm2(rm2 rm2Var, int i, int i2) {
        this.a = rm2Var;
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

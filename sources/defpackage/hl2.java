package defpackage;
public final class hl2 {
    public final il2 a;
    public final int b;
    public final int c;

    public hl2(il2 il2Var, int i, int i2) {
        this.a = il2Var;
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

package defpackage;
public final class il2 {
    public final jl2 a;
    public final int b;
    public final int c;

    public il2(jl2 jl2Var, int i, int i2) {
        this.a = jl2Var;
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

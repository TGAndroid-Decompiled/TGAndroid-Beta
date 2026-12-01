package defpackage;
public final class llb {
    public int a;
    public float b;
    public float c;

    public llb(float f, float f2, int i) {
        this.a = i;
        this.b = f;
        this.c = f2;
    }

    public final Object clone() {
        return new llb(this.b, this.c, this.a);
    }
}

package defpackage;
public final class rnb {
    public int a;
    public float b;
    public float c;

    public rnb(float f, float f2, int i) {
        this.a = i;
        this.b = f;
        this.c = f2;
    }

    public final Object clone() {
        return new rnb(this.b, this.c, this.a);
    }
}

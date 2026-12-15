package defpackage;
public final class pqb {
    public int a;
    public float b;
    public float c;

    public pqb(float f, float f2, int i) {
        this.a = i;
        this.b = f;
        this.c = f2;
    }

    public final Object clone() {
        return new pqb(this.b, this.c, this.a);
    }
}

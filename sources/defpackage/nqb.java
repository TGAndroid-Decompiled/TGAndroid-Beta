package defpackage;
public final class nqb {
    public int a;
    public float b;
    public float c;

    public nqb(float f, float f2, int i) {
        this.a = i;
        this.b = f;
        this.c = f2;
    }

    public final Object clone() {
        return new nqb(this.b, this.c, this.a);
    }
}

package defpackage;
public final class cqb {
    public int a;
    public float b;
    public float c;

    public cqb(float f, float f2, int i) {
        this.a = i;
        this.b = f;
        this.c = f2;
    }

    public final Object clone() {
        return new cqb(this.b, this.c, this.a);
    }
}

package defpackage;
public final class jqb {
    public int a;
    public float b;
    public float c;

    public jqb(float f, float f2, int i) {
        this.a = i;
        this.b = f;
        this.c = f2;
    }

    public final Object clone() {
        return new jqb(this.b, this.c, this.a);
    }
}

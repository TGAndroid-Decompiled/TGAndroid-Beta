package defpackage;
public final class vsb {
    public int a;
    public float b;
    public float c;

    public vsb(float f, float f2, int i) {
        this.a = i;
        this.b = f;
        this.c = f2;
    }

    public final Object clone() {
        return new vsb(this.b, this.c, this.a);
    }
}

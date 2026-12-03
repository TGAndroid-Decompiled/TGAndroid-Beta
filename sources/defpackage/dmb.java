package defpackage;
public final class dmb {
    public int a;
    public float b;
    public float c;

    public dmb(float f, float f2, int i) {
        this.a = i;
        this.b = f;
        this.c = f2;
    }

    public final Object clone() {
        return new dmb(this.b, this.c, this.a);
    }
}

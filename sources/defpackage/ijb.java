package defpackage;
public final class ijb {
    public int a;
    public float b;
    public float c;

    public ijb(float f, float f2, int i) {
        this.a = i;
        this.b = f;
        this.c = f2;
    }

    public final Object clone() {
        return new ijb(this.b, this.c, this.a);
    }
}

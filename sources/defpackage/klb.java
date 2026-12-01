package defpackage;
public final class klb {
    public int a;
    public float b;
    public float c;

    public klb(float f, float f2, int i) {
        this.a = i;
        this.b = f;
        this.c = f2;
    }

    public final Object clone() {
        return new klb(this.b, this.c, this.a);
    }
}

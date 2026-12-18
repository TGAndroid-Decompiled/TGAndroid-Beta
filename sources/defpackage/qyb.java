package defpackage;
public final class qyb {
    public int a;
    public float b;
    public float c;

    public qyb(float f, float f2, int i) {
        this.a = i;
        this.b = f;
        this.c = f2;
    }

    public final Object clone() {
        return new qyb(this.b, this.c, this.a);
    }
}

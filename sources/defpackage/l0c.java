package defpackage;
public final class l0c {
    public int a;
    public float b;
    public float c;

    public l0c(float f, float f2, int i) {
        this.a = i;
        this.b = f;
        this.c = f2;
    }

    public final Object clone() {
        return new l0c(this.b, this.c, this.a);
    }
}

package defpackage;
public final class s0c {
    public int a;
    public float b;
    public float c;

    public s0c(float f, float f2, int i) {
        this.a = i;
        this.b = f;
        this.c = f2;
    }

    public final Object clone() {
        return new s0c(this.b, this.c, this.a);
    }
}

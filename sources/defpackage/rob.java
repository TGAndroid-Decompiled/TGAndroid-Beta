package defpackage;
public final class rob {
    public int a;
    public float b;
    public float c;

    public rob(float f, float f2, int i) {
        this.a = i;
        this.b = f;
        this.c = f2;
    }

    public final Object clone() {
        return new rob(this.b, this.c, this.a);
    }
}

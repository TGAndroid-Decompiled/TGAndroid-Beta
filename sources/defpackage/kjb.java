package defpackage;
public final class kjb {
    public int a;
    public float b;
    public float c;

    public kjb(float f, float f2, int i) {
        this.a = i;
        this.b = f;
        this.c = f2;
    }

    public final Object clone() {
        return new kjb(this.b, this.c, this.a);
    }
}

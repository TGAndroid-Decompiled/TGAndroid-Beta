package defpackage;
public final class hlb {
    public int a;
    public float b;
    public float c;

    public hlb(float f, float f2, int i) {
        this.a = i;
        this.b = f;
        this.c = f2;
    }

    public final Object clone() {
        return new hlb(this.b, this.c, this.a);
    }
}

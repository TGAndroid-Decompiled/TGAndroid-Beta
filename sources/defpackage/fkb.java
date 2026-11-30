package defpackage;
public final class fkb {
    public int a;
    public float b;
    public float c;

    public fkb(float f, float f2, int i) {
        this.a = i;
        this.b = f;
        this.c = f2;
    }

    public final Object clone() {
        return new fkb(this.b, this.c, this.a);
    }
}

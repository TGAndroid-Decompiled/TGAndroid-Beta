package defpackage;
public final class vqb {
    public int a;
    public float b;
    public float c;

    public vqb(float f, float f2, int i) {
        this.a = i;
        this.b = f;
        this.c = f2;
    }

    public final Object clone() {
        return new vqb(this.b, this.c, this.a);
    }
}

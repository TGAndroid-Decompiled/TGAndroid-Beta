package defpackage;
public final class vob {
    public int a;
    public float b;
    public float c;

    public vob(float f, float f2, int i) {
        this.a = i;
        this.b = f;
        this.c = f2;
    }

    public final Object clone() {
        return new vob(this.b, this.c, this.a);
    }
}

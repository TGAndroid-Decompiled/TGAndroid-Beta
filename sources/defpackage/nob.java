package defpackage;
public final class nob {
    public int a;
    public float b;
    public float c;

    public nob(float f, float f2, int i) {
        this.a = i;
        this.b = f;
        this.c = f2;
    }

    public final Object clone() {
        return new nob(this.b, this.c, this.a);
    }
}

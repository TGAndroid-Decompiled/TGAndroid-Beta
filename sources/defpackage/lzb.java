package defpackage;
public final class lzb {
    public int a;
    public float b;
    public float c;

    public lzb(float f, float f2, int i) {
        this.a = i;
        this.b = f;
        this.c = f2;
    }

    public final Object clone() {
        return new lzb(this.b, this.c, this.a);
    }
}

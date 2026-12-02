package defpackage;
public final class emb {
    public int a;
    public float b;
    public float c;

    public emb(float f, float f2, int i) {
        this.a = i;
        this.b = f;
        this.c = f2;
    }

    public final Object clone() {
        return new emb(this.b, this.c, this.a);
    }
}

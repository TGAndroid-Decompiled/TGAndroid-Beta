package defpackage;
public final class sva extends so4 {
    public final qva a;
    public final rva b;
    public float c = 1.0f;

    public sva(qva qvaVar, rva rvaVar) {
        this.a = qvaVar;
        this.b = rvaVar;
    }

    @Override
    public final float a(Object obj) {
        return this.a.get(obj) * this.c;
    }

    @Override
    public final void b(Object obj, float f) {
        this.b.b(obj, f / this.c);
    }
}

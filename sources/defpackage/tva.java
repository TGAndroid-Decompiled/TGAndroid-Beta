package defpackage;
public final class tva extends to4 {
    public final rva a;
    public final sva b;
    public float c = 1.0f;

    public tva(rva rvaVar, sva svaVar) {
        this.a = rvaVar;
        this.b = svaVar;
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

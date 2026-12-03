package defpackage;
public final class qra extends mn4 {
    public final ora a;
    public final pra b;
    public float c = 1.0f;

    public qra(ora oraVar, pra praVar) {
        this.a = oraVar;
        this.b = praVar;
    }

    @Override
    public final float a(Object obj) {
        return this.a.get(obj) * this.c;
    }

    @Override
    public final void b(Object obj, float f) {
        this.b.d(obj, f / this.c);
    }
}

package defpackage;
public final class rra extends on4 {
    public final pra a;
    public final qra b;
    public float c = 1.0f;

    public rra(pra praVar, qra qraVar) {
        this.a = praVar;
        this.b = qraVar;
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

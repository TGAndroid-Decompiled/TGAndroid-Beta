package defpackage;
public final class dta extends xn4 {
    public final bta a;
    public final cta b;
    public float c = 1.0f;

    public dta(bta btaVar, cta ctaVar) {
        this.a = btaVar;
        this.b = ctaVar;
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

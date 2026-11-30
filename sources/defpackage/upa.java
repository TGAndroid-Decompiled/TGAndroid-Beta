package defpackage;
public final class upa extends wl4 {
    public final spa a;
    public final tpa b;
    public float c = 1.0f;

    public upa(spa spaVar, tpa tpaVar) {
        this.a = spaVar;
        this.b = tpaVar;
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

package defpackage;
public final class qta extends yn4 {
    public final ota a;
    public final pta b;
    public float c = 1.0f;

    public qta(ota otaVar, pta ptaVar) {
        this.a = otaVar;
        this.b = ptaVar;
    }

    @Override
    public final float a(Object obj) {
        return this.a.get(obj) * this.c;
    }

    @Override
    public final void b(Object obj, float f) {
        this.b.c(obj, f / this.c);
    }
}

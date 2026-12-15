package defpackage;
public final class pva extends qo4 {
    public final nva a;
    public final ova b;
    public float c = 1.0f;

    public pva(nva nvaVar, ova ovaVar) {
        this.a = nvaVar;
        this.b = ovaVar;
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

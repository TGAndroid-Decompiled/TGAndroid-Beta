package defpackage;
public final class f5b extends kt4 {
    public final d5b a;
    public final e5b b;
    public float c = 1.0f;

    public f5b(d5b d5bVar, e5b e5bVar) {
        this.a = d5bVar;
        this.b = e5bVar;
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

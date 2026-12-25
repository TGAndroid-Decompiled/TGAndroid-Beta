package defpackage;
public final class n4b extends pt4 {
    public final l4b a;
    public final m4b b;
    public float c = 1.0f;

    public n4b(l4b l4bVar, m4b m4bVar) {
        this.a = l4bVar;
        this.b = m4bVar;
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

package defpackage;
public final class q3b extends ls4 {
    public final o3b a;
    public final p3b b;
    public float c = 1.0f;

    public q3b(o3b o3bVar, p3b p3bVar) {
        this.a = o3bVar;
        this.b = p3bVar;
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

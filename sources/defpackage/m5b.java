package defpackage;
public final class m5b extends rt4 {
    public final k5b a;
    public final l5b b;
    public float c = 1.0f;

    public m5b(k5b k5bVar, l5b l5bVar) {
        this.a = k5bVar;
        this.b = l5bVar;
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

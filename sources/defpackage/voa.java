package defpackage;
public final class voa extends zl4 {
    public final toa a;
    public final uoa b;
    public float c = 1.0f;

    public voa(toa toaVar, uoa uoaVar) {
        this.a = toaVar;
        this.b = uoaVar;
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

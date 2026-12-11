package defpackage;
public final class hua extends co4 {
    public final fua a;
    public final gua b;
    public float c = 1.0f;

    public hua(fua fuaVar, gua guaVar) {
        this.a = fuaVar;
        this.b = guaVar;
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

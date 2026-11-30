package defpackage;
public final class noa extends rl4 {
    public final loa a;
    public final moa b;
    public float c = 1.0f;

    public noa(loa loaVar, moa moaVar) {
        this.a = loaVar;
        this.b = moaVar;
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

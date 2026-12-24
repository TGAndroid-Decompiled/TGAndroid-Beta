package defpackage;
public final class uxa extends ro4 {
    public final sxa a;
    public final txa b;
    public float c = 1.0f;

    public uxa(sxa sxaVar, txa txaVar) {
        this.a = sxaVar;
        this.b = txaVar;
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

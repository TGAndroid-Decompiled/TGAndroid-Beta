package defpackage;
public final class nua extends do4 {
    public final lua a;
    public final mua b;
    public float c = 1.0f;

    public nua(lua luaVar, mua muaVar) {
        this.a = luaVar;
        this.b = muaVar;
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

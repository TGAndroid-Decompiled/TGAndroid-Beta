package defpackage;
public final class rya implements gz2, d03 {
    public final gz2 a;
    public final tz2 b;

    public rya(gz2 gz2Var, tz2 tz2Var) {
        this.a = gz2Var;
        this.b = tz2Var;
    }

    @Override
    public final d03 getCallerFrame() {
        gz2 gz2Var = this.a;
        if (gz2Var instanceof d03) {
            return (d03) gz2Var;
        }
        return null;
    }

    @Override
    public final tz2 getContext() {
        return this.b;
    }

    @Override
    public final void resumeWith(Object obj) {
        this.a.resumeWith(obj);
    }
}

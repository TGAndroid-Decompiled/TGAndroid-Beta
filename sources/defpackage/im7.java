package defpackage;
public final class im7 implements va1, rsc {
    public final xa1 a;
    public final jm7 b;

    public im7(jm7 jm7Var, xa1 xa1Var) {
        this.b = jm7Var;
        this.a = xa1Var;
    }

    @Override
    public final void a(z2a z2aVar, int i) {
        this.a.a(z2aVar, i);
    }

    @Override
    public final sy5 b(Object obj, mt4 mt4Var) {
        jm7 jm7Var = this.b;
        wa1 wa1Var = new wa1(jm7Var, this);
        sy5 E = this.a.E((edc) obj, wa1Var);
        if (E != null) {
            jm7.h.set(jm7Var, null);
        }
        return E;
    }

    @Override
    public final void e(Object obj) {
        this.a.e(obj);
    }

    @Override
    public final xx2 getContext() {
        return this.a.e;
    }

    @Override
    public final void resumeWith(Object obj) {
        this.a.resumeWith(obj);
    }
}

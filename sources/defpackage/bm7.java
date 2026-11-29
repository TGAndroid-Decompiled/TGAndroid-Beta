package defpackage;
public final class bm7 implements vb1, rrc {
    public final xb1 a;
    public final cm7 b;

    public bm7(cm7 cm7Var, xb1 xb1Var) {
        this.b = cm7Var;
        this.a = xb1Var;
    }

    @Override
    public final void a(a2a a2aVar, int i) {
        this.a.a(a2aVar, i);
    }

    @Override
    public final ky5 b(Object obj, mt4 mt4Var) {
        cm7 cm7Var = this.b;
        wb1 wb1Var = new wb1(cm7Var, this);
        ky5 E = this.a.E((icc) obj, wb1Var);
        if (E != null) {
            cm7.h.set(cm7Var, null);
        }
        return E;
    }

    @Override
    public final void e(Object obj) {
        this.a.e(obj);
    }

    @Override
    public final sy2 getContext() {
        return this.a.e;
    }

    @Override
    public final void resumeWith(Object obj) {
        this.a.resumeWith(obj);
    }
}

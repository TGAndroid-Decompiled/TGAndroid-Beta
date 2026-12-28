package defpackage;
public final class nq7 implements jc1, tlf {
    public final lc1 a;
    public final oq7 b;

    public nq7(oq7 oq7Var, lc1 lc1Var) {
        this.b = oq7Var;
        this.a = lc1Var;
    }

    @Override
    public final void a(p7a p7aVar, int i) {
        this.a.a(p7aVar, i);
    }

    @Override
    public final lv2 b(Object obj, mx4 mx4Var) {
        oq7 oq7Var = this.b;
        kc1 kc1Var = new kc1(oq7Var, this);
        lv2 E = this.a.E((j4f) obj, kc1Var);
        if (E != null) {
            oq7.h.set(oq7Var, null);
        }
        return E;
    }

    @Override
    public final void e(Object obj) {
        this.a.e(obj);
    }

    @Override
    public final hz2 getContext() {
        return this.a.e;
    }

    @Override
    public final void resumeWith(Object obj) {
        this.a.resumeWith(obj);
    }
}

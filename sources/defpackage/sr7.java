package defpackage;
public final class sr7 implements kc1, npf {
    public final mc1 a;
    public final tr7 b;

    public sr7(tr7 tr7Var, mc1 mc1Var) {
        this.b = tr7Var;
        this.a = mc1Var;
    }

    @Override
    public final void a(k9a k9aVar, int i) {
        this.a.a(k9aVar, i);
    }

    @Override
    public final mv2 b(Object obj, nx4 nx4Var) {
        tr7 tr7Var = this.b;
        lc1 lc1Var = new lc1(tr7Var, this);
        mv2 E = this.a.E((a8f) obj, lc1Var);
        if (E != null) {
            tr7.h.set(tr7Var, null);
        }
        return E;
    }

    @Override
    public final void e(Object obj) {
        this.a.e(obj);
    }

    @Override
    public final jz2 getContext() {
        return this.a.e;
    }

    @Override
    public final void resumeWith(Object obj) {
        this.a.resumeWith(obj);
    }
}

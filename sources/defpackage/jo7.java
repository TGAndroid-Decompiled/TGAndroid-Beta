package defpackage;
public final class jo7 implements ub1, gwc {
    public final wb1 a;
    public final ko7 b;

    public jo7(ko7 ko7Var, wb1 wb1Var) {
        this.b = ko7Var;
        this.a = wb1Var;
    }

    @Override
    public final void a(a6a a6aVar, int i) {
        this.a.a(a6aVar, i);
    }

    @Override
    public final ct8 b(Object obj, lv4 lv4Var) {
        ko7 ko7Var = this.b;
        vb1 vb1Var = new vb1(ko7Var, this);
        ct8 E = this.a.E((vgc) obj, vb1Var);
        if (E != null) {
            ko7.h.set(ko7Var, null);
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

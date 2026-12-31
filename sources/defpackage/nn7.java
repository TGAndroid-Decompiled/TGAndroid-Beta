package defpackage;
public final class nn7 implements vb1, qxf {
    public final xb1 a;
    public final on7 b;

    public nn7(on7 on7Var, xb1 xb1Var) {
        this.b = on7Var;
        this.a = xb1Var;
    }

    @Override
    public final void a(j3a j3aVar, int i) {
        this.a.a(j3aVar, i);
    }

    @Override
    public final xt2 b(Object obj, xu4 xu4Var) {
        on7 on7Var = this.b;
        wb1 wb1Var = new wb1(on7Var, this);
        xt2 E = this.a.E((fgf) obj, wb1Var);
        if (E != null) {
            on7.h.set(on7Var, null);
        }
        return E;
    }

    @Override
    public final void e(Object obj) {
        this.a.e(obj);
    }

    @Override
    public final ux2 getContext() {
        return this.a.e;
    }

    @Override
    public final void resumeWith(Object obj) {
        this.a.resumeWith(obj);
    }
}

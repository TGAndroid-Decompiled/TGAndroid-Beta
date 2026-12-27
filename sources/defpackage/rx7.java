package defpackage;
public final class rx7 implements rd1, gve {
    public final td1 a;
    public final sx7 b;

    public rx7(sx7 sx7Var, td1 td1Var) {
        this.b = sx7Var;
        this.a = td1Var;
    }

    @Override
    public final void a(jha jhaVar, int i) {
        this.a.a(jhaVar, i);
    }

    @Override
    public final dy2 b(Object obj, m15 m15Var) {
        sx7 sx7Var = this.b;
        sd1 sd1Var = new sd1(sx7Var, this);
        dy2 E = this.a.E((rde) obj, sd1Var);
        if (E != null) {
            sx7.h.set(sx7Var, null);
        }
        return E;
    }

    @Override
    public final void e(Object obj) {
        this.a.e(obj);
    }

    @Override
    public final c23 getContext() {
        return this.a.e;
    }

    @Override
    public final void resumeWith(Object obj) {
        this.a.resumeWith(obj);
    }
}

package defpackage;
public final class hx7 implements vd1, pad {
    public final xd1 a;
    public final ix7 b;

    public hx7(ix7 ix7Var, xd1 xd1Var) {
        this.b = ix7Var;
        this.a = xd1Var;
    }

    @Override
    public final void a(rga rgaVar, int i) {
        this.a.a(rgaVar, i);
    }

    @Override
    public final a36 b(Object obj, q15 q15Var) {
        ix7 ix7Var = this.b;
        wd1 wd1Var = new wd1(ix7Var, this);
        a36 E = this.a.E((etc) obj, wd1Var);
        if (E != null) {
            ix7.h.set(ix7Var, null);
        }
        return E;
    }

    @Override
    public final void e(Object obj) {
        this.a.e(obj);
    }

    @Override
    public final i23 getContext() {
        return this.a.e;
    }

    @Override
    public final void resumeWith(Object obj) {
        this.a.resumeWith(obj);
    }
}

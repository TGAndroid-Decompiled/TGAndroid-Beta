package defpackage;
public final class in7 implements hb1, wtc {
    public final jb1 a;
    public final jn7 b;

    public in7(jn7 jn7Var, jb1 jb1Var) {
        this.b = jn7Var;
        this.a = jb1Var;
    }

    @Override
    public final void a(c4a c4aVar, int i) {
        this.a.a(c4aVar, i);
    }

    @Override
    public final yd3 b(Object obj, iu4 iu4Var) {
        jn7 jn7Var = this.b;
        ib1 ib1Var = new ib1(jn7Var, this);
        yd3 E = this.a.E((lec) obj, ib1Var);
        if (E != null) {
            jn7.h.set(jn7Var, null);
        }
        return E;
    }

    @Override
    public final void e(Object obj) {
        this.a.e(obj);
    }

    @Override
    public final qy2 getContext() {
        return this.a.e;
    }

    @Override
    public final void resumeWith(Object obj) {
        this.a.resumeWith(obj);
    }
}

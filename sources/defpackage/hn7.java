package defpackage;
public final class hn7 implements hb1, rtc {
    public final jb1 a;
    public final in7 b;

    public hn7(in7 in7Var, jb1 jb1Var) {
        this.b = in7Var;
        this.a = jb1Var;
    }

    @Override
    public final void a(y3a y3aVar, int i) {
        this.a.a(y3aVar, i);
    }

    @Override
    public final yd3 b(Object obj, iu4 iu4Var) {
        in7 in7Var = this.b;
        ib1 ib1Var = new ib1(in7Var, this);
        yd3 E = this.a.E((gec) obj, ib1Var);
        if (E != null) {
            in7.h.set(in7Var, null);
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

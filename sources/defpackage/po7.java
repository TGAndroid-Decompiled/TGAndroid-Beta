package defpackage;
public final class po7 implements zb1, nwc {
    public final bc1 a;
    public final qo7 b;

    public po7(qo7 qo7Var, bc1 bc1Var) {
        this.b = qo7Var;
        this.a = bc1Var;
    }

    @Override
    public final void a(k6a k6aVar, int i) {
        this.a.a(k6aVar, i);
    }

    @Override
    public final xu5 b(Object obj, qv4 qv4Var) {
        qo7 qo7Var = this.b;
        ac1 ac1Var = new ac1(qo7Var, this);
        xu5 E = this.a.E((chc) obj, ac1Var);
        if (E != null) {
            qo7.h.set(qo7Var, null);
        }
        return E;
    }

    @Override
    public final void e(Object obj) {
        this.a.e(obj);
    }

    @Override
    public final oz2 getContext() {
        return this.a.e;
    }

    @Override
    public final void resumeWith(Object obj) {
        this.a.resumeWith(obj);
    }
}

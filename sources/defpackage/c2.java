package defpackage;
public abstract class c2 implements sx2 {
    public final tx2 a;

    public c2(tx2 tx2Var) {
        this.a = tx2Var;
    }

    @Override
    public final Object fold(Object obj, vu4 vu4Var) {
        return vu4Var.invoke(obj, this);
    }

    @Override
    public sx2 get(tx2 tx2Var) {
        return rqh.a(this, tx2Var);
    }

    @Override
    public final tx2 getKey() {
        return this.a;
    }

    @Override
    public ux2 minusKey(tx2 tx2Var) {
        return rqh.b(this, tx2Var);
    }

    @Override
    public final ux2 plus(ux2 ux2Var) {
        return rqh.c(this, ux2Var);
    }
}

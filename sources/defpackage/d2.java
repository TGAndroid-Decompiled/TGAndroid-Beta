package defpackage;
public abstract class d2 implements oy2 {
    public final py2 a;

    public d2(py2 py2Var) {
        this.a = py2Var;
    }

    @Override
    public final Object fold(Object obj, gu4 gu4Var) {
        return gu4Var.invoke(obj, this);
    }

    @Override
    public oy2 get(py2 py2Var) {
        return hje.a(this, py2Var);
    }

    @Override
    public final py2 getKey() {
        return this.a;
    }

    @Override
    public qy2 minusKey(py2 py2Var) {
        return hje.b(this, py2Var);
    }

    @Override
    public final qy2 plus(qy2 qy2Var) {
        return hje.c(this, qy2Var);
    }
}

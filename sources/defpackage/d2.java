package defpackage;
public abstract class d2 implements qy2 {
    public final ry2 a;

    public d2(ry2 ry2Var) {
        this.a = ry2Var;
    }

    @Override
    public final Object fold(Object obj, kt4 kt4Var) {
        return kt4Var.invoke(obj, this);
    }

    @Override
    public qy2 get(ry2 ry2Var) {
        return r7e.a(this, ry2Var);
    }

    @Override
    public final ry2 getKey() {
        return this.a;
    }

    @Override
    public sy2 minusKey(ry2 ry2Var) {
        return r7e.b(this, ry2Var);
    }

    @Override
    public final sy2 plus(sy2 sy2Var) {
        return r7e.c(this, sy2Var);
    }
}

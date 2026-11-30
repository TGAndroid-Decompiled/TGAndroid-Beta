package defpackage;
public abstract class d2 implements tx2 {
    public final ux2 a;

    public d2(ux2 ux2Var) {
        this.a = ux2Var;
    }

    @Override
    public final Object fold(Object obj, ft4 ft4Var) {
        return ft4Var.invoke(obj, this);
    }

    @Override
    public tx2 get(ux2 ux2Var) {
        return x1e.a(this, ux2Var);
    }

    @Override
    public final ux2 getKey() {
        return this.a;
    }

    @Override
    public vx2 minusKey(ux2 ux2Var) {
        return x1e.b(this, ux2Var);
    }

    @Override
    public final vx2 plus(vx2 vx2Var) {
        return x1e.c(this, vx2Var);
    }
}

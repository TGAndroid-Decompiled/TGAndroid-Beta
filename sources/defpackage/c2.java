package defpackage;
public abstract class c2 implements a23 {
    public final b23 a;

    public c2(b23 b23Var) {
        this.a = b23Var;
    }

    @Override
    public final Object fold(Object obj, k15 k15Var) {
        return k15Var.invoke(obj, this);
    }

    @Override
    public a23 get(b23 b23Var) {
        return fmg.a(this, b23Var);
    }

    @Override
    public final b23 getKey() {
        return this.a;
    }

    @Override
    public c23 minusKey(b23 b23Var) {
        return fmg.b(this, b23Var);
    }

    @Override
    public final c23 plus(c23 c23Var) {
        return fmg.c(this, c23Var);
    }
}

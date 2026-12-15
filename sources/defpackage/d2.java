package defpackage;
public abstract class d2 implements b03 {
    public final c03 a;

    public d2(c03 c03Var) {
        this.a = c03Var;
    }

    @Override
    public final Object fold(Object obj, hw4 hw4Var) {
        return hw4Var.invoke(obj, this);
    }

    @Override
    public b03 get(c03 c03Var) {
        return zoe.a(this, c03Var);
    }

    @Override
    public final c03 getKey() {
        return this.a;
    }

    @Override
    public d03 minusKey(c03 c03Var) {
        return zoe.b(this, c03Var);
    }

    @Override
    public final d03 plus(d03 d03Var) {
        return zoe.c(this, d03Var);
    }
}

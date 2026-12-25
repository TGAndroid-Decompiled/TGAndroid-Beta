package defpackage;
public abstract class c2 implements g23 {
    public final h23 a;

    public c2(h23 h23Var) {
        this.a = h23Var;
    }

    @Override
    public final Object fold(Object obj, o15 o15Var) {
        return o15Var.invoke(obj, this);
    }

    @Override
    public g23 get(h23 h23Var) {
        return q1f.a(this, h23Var);
    }

    @Override
    public final h23 getKey() {
        return this.a;
    }

    @Override
    public i23 minusKey(h23 h23Var) {
        return q1f.b(this, h23Var);
    }

    @Override
    public final i23 plus(i23 i23Var) {
        return q1f.c(this, i23Var);
    }
}

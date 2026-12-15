package defpackage;
public abstract class d2 implements b03 {
    public final c03 a;

    public d2(c03 c03Var) {
        this.a = c03Var;
    }

    @Override
    public final Object fold(Object obj, jw4 jw4Var) {
        return jw4Var.invoke(obj, this);
    }

    @Override
    public b03 get(c03 c03Var) {
        return bpe.a(this, c03Var);
    }

    @Override
    public final c03 getKey() {
        return this.a;
    }

    @Override
    public d03 minusKey(c03 c03Var) {
        return bpe.b(this, c03Var);
    }

    @Override
    public final d03 plus(d03 d03Var) {
        return bpe.c(this, d03Var);
    }
}

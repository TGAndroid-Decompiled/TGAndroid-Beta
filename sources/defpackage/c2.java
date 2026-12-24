package defpackage;
public abstract class c2 implements i23 {
    public final j23 a;

    public c2(j23 j23Var) {
        this.a = j23Var;
    }

    @Override
    public final Object fold(Object obj, q15 q15Var) {
        return q15Var.invoke(obj, this);
    }

    @Override
    public i23 get(j23 j23Var) {
        return t2f.a(this, j23Var);
    }

    @Override
    public final j23 getKey() {
        return this.a;
    }

    @Override
    public k23 minusKey(j23 j23Var) {
        return t2f.b(this, j23Var);
    }

    @Override
    public final k23 plus(k23 k23Var) {
        return t2f.c(this, k23Var);
    }
}

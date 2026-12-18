package defpackage;
public abstract class gyb extends w03 implements v05 {
    private final int arity;

    public gyb(int i, v03 v03Var) {
        super(v03Var);
        this.arity = i;
    }

    @Override
    public int getArity() {
        return this.arity;
    }

    @Override
    public String toString() {
        if (getCompletion() == null) {
            po9.a.getClass();
            return qo9.a(this);
        }
        return super.toString();
    }
}

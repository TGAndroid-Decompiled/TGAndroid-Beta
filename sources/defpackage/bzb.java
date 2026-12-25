package defpackage;
public abstract class bzb extends w13 implements y15 {
    private final int arity;

    public bzb(int i, v13 v13Var) {
        super(v13Var);
        this.arity = i;
    }

    @Override
    public int getArity() {
        return this.arity;
    }

    @Override
    public String toString() {
        if (getCompletion() == null) {
            ip9.a.getClass();
            return jp9.a(this);
        }
        return super.toString();
    }
}

package defpackage;
public abstract class i0c extends y13 implements a25 {
    private final int arity;

    public i0c(int i, x13 x13Var) {
        super(x13Var);
        this.arity = i;
    }

    @Override
    public int getArity() {
        return this.arity;
    }

    @Override
    public String toString() {
        if (getCompletion() == null) {
            iq9.a.getClass();
            return jq9.a(this);
        }
        return super.toString();
    }
}

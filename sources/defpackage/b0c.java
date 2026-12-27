package defpackage;
public abstract class b0c extends q13 implements u15 {
    private final int arity;

    public b0c(int i, p13 p13Var) {
        super(p13Var);
        this.arity = i;
    }

    @Override
    public int getArity() {
        return this.arity;
    }

    @Override
    public String toString() {
        if (getCompletion() == null) {
            cq9.a.getClass();
            return dq9.a(this);
        }
        return super.toString();
    }
}

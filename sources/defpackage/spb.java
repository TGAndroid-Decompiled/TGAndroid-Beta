package defpackage;
public abstract class spb extends rz2 implements ow4 {
    private final int arity;

    public spb(int i, qz2 qz2Var) {
        super(qz2Var);
        this.arity = i;
    }

    @Override
    public int getArity() {
        return this.arity;
    }

    @Override
    public String toString() {
        if (getCompletion() == null) {
            oh9.a.getClass();
            return ph9.a(this);
        }
        return super.toString();
    }
}

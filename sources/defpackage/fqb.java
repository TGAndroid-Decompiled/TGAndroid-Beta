package defpackage;
public abstract class fqb extends rz2 implements tw4 {
    private final int arity;

    public fqb(int i, qz2 qz2Var) {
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
            uh9.a.getClass();
            return vh9.a(this);
        }
        return super.toString();
    }
}

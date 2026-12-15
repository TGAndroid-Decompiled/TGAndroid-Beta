package defpackage;
public abstract class dqb extends rz2 implements rw4 {
    private final int arity;

    public dqb(int i, qz2 qz2Var) {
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
            sh9.a.getClass();
            return th9.a(this);
        }
        return super.toString();
    }
}

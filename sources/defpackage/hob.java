package defpackage;
public abstract class hob extends ez2 implements bw4 {
    private final int arity;

    public hob(int i, dz2 dz2Var) {
        super(dz2Var);
        this.arity = i;
    }

    @Override
    public int getArity() {
        return this.arity;
    }

    @Override
    public String toString() {
        if (getCompletion() == null) {
            mg9.a.getClass();
            return ng9.a(this);
        }
        return super.toString();
    }
}
